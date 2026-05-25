package com.example.go_capai

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

class OnboardingAdapter : RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    private val layouts = listOf(
        R.layout.fragment_onboarding1,
        R.layout.smart_tracking,
        R.layout.onboarding_wishlist,
        R.layout.financial_insights
    )

    class OnboardingViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun getItemCount(): Int = layouts.size

    override fun getItemViewType(position: Int): Int = position

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(layouts[viewType], parent, false)

        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {

        if (position == 1) {
            val btnNext = holder.itemView.findViewById<View>(R.id.btnNextSmart)

            btnNext.setOnClickListener {
                val viewPager = holder.itemView.rootView
                    .findViewById<ViewPager2>(R.id.viewPagerOnboarding)

                viewPager.currentItem = 2
            }
        }

        if (position == 2) {
            val btnNext = holder.itemView.findViewById<View>(R.id.btnNextWishlist)

            btnNext.setOnClickListener {
                val viewPager = holder.itemView.rootView
                    .findViewById<ViewPager2>(R.id.viewPagerOnboarding)

                viewPager.currentItem = 3
            }
        }
        if (position == 3) {

            val btnGetStarted =
                holder.itemView.findViewById<View>(R.id.btnGetStarted)

            btnGetStarted.setOnClickListener {

                val context = holder.itemView.context

                val intent = android.content.Intent(
                    context,
                    LoginActivity::class.java
                )

                context.startActivity(intent)
            }
        }
    }
}