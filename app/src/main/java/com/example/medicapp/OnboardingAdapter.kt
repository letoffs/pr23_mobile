package com.example.medicapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OnboardingAdapter(
    private val context: android.content.Context,
    private val onSkipClick: () -> Unit,
    private val onFinishClick: () -> Unit
) : RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    private val titles = listOf("Анализы", "Уведомления", "Мониторинг")
    private val descriptions = listOf(
        "Экспресс сбор и получение проб",
        "Вы быстро узнаете о результатах",
        "Наши врачи всегда наблюдают за вашими показателями здоровья"
    )
    private val images = listOf(
        R.drawable.ic_onboarding_illustration,
        R.drawable.ic_notifications,
        R.drawable.ic_monitoring
    )
    private val dots = listOf(
        R.drawable.ic_group,
        R.drawable.ic_group2,
        R.drawable.ic_group3
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_onboarding, parent, false)
        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = 3

    inner class OnboardingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(position: Int) {
            itemView.findViewById<TextView>(R.id.tvOnboardingTitle).text = titles[position]
            itemView.findViewById<TextView>(R.id.tvOnboardingDescription).text = descriptions[position]
            itemView.findViewById<ImageView>(R.id.ivOnboardingImage).setImageResource(images[position])
            itemView.findViewById<ImageView>(R.id.ivDots).setImageResource(dots[position])

            val tvAction = itemView.findViewById<TextView>(R.id.tvAction)
            if (position == 2) {
                tvAction.text = "Завершить"
                tvAction.setOnClickListener { onFinishClick() }
            } else {
                tvAction.text = "Пропустить"
                tvAction.setOnClickListener { onSkipClick() }
            }
        }
    }
}