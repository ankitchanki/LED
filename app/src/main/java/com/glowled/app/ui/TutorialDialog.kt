package com.glowled.app.ui

import android.animation.ValueAnimator
import android.content.DialogInterface
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.glowled.app.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/** A single dialog window for every tutorial page, with interactive left/right swiping. */
internal object TutorialDialog {
    private val sections = intArrayOf(
        R.string.tutorial_swipe, R.string.tutorial_test, R.string.tutorial_setup,
        R.string.tutorial_styles, R.string.tutorial_transfers, R.string.tutorial_battery,
        R.string.tutorial_messages, R.string.tutorial_power,
    )

    fun show(activity: AppCompatActivity, onDismiss: () -> Unit): AlertDialog {
        fun dp(value: Int) = (value * activity.resources.displayMetrics.density).toInt()
        val pager = ViewPager2(activity).apply {
            adapter = SectionsAdapter(activity)
            offscreenPageLimit = 1
            installSwipeMotion()
        }
        // Keep a stable card height between steps to avoid repositioning the whole dialog.
        // Steps themselves scroll vertically for smaller windows and large font sizes.
        val height = (activity.resources.configuration.screenHeightDp * 0.43f)
            .toInt().coerceIn(100, 280)
        val body = FrameLayout(activity).apply {
            addView(pager, FrameLayout.LayoutParams(-1, dp(height)))
        }
        val dialog = MaterialAlertDialogBuilder(activity, R.style.ThemeOverlay_GlowLED_Tutorial)
            .setTitle(activity.getString(R.string.tutorial_step, 1, sections.size))
            .setView(body)
            .setNeutralButton(R.string.tutorial_back, null)
            .setNegativeButton(R.string.tutorial_later, null)
            .setPositiveButton(R.string.tutorial_next, null)
            .create()
        var idle = true
        val callback = object : ViewPager2.OnPageChangeCallback() {
            private fun update(position: Int) {
                dialog.setTitle(activity.getString(R.string.tutorial_step, position + 1, sections.size))
                dialog.getButton(DialogInterface.BUTTON_NEUTRAL)?.apply {
                    visibility = if (position == 0) View.INVISIBLE else View.VISIBLE
                    isEnabled = idle && position > 0
                }
                dialog.getButton(DialogInterface.BUTTON_POSITIVE)?.apply {
                    setText(if (position == sections.lastIndex) R.string.tutorial_done else R.string.tutorial_next)
                    isEnabled = idle
                }
            }

            override fun onPageSelected(position: Int) { update(position) }
            override fun onPageScrollStateChanged(state: Int) {
                idle = state == ViewPager2.SCROLL_STATE_IDLE
                update(pager.currentItem)
            }
        }
        dialog.setOnShowListener {
            pager.registerOnPageChangeCallback(callback)
            callback.onPageSelected(pager.currentItem)
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setOnClickListener {
                if (idle) pager.setCurrentItem(UiMotion.nextStep(pager.currentItem, -1, sections.size),
                    ValueAnimator.areAnimatorsEnabled())
            }
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener {
                if (idle) {
                    if (pager.currentItem == sections.lastIndex) dialog.dismiss()
                    else pager.setCurrentItem(UiMotion.nextStep(pager.currentItem, 1, sections.size),
                        ValueAnimator.areAnimatorsEnabled())
                }
            }
        }
        dialog.setOnDismissListener {
            pager.unregisterOnPageChangeCallback(callback)
            onDismiss()
        }
        dialog.show()
        return dialog
    }

    private class SectionsAdapter(private val activity: AppCompatActivity) :
        RecyclerView.Adapter<SectionsAdapter.Holder>() {
        class Holder(val scroll: ScrollView, val content: TextView) : RecyclerView.ViewHolder(scroll)
        override fun getItemCount() = sections.size

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
            fun dp(value: Int) = (activity.resources.displayMetrics.density * value).toInt()
            val message = TextView(activity).apply {
                setTextAppearance(com.google.android.material.R.style.TextAppearance_Material3_BodyMedium)
                setTextColor(activity.getColor(R.color.text_primary))
                setLineSpacing(dp(2).toFloat(), 1f)
                setPadding(dp(24), dp(12), dp(24), dp(12))
            }
            return Holder(ScrollView(activity).apply {
                layoutParams = ViewGroup.LayoutParams(-1, -1)
                isFillViewport = true
                addView(message, FrameLayout.LayoutParams(-1, -2))
            }, message)
        }

        override fun onBindViewHolder(holder: Holder, position: Int) {
            holder.content.setText(sections[position])
            holder.scroll.scrollTo(0, 0)
        }
    }
}
