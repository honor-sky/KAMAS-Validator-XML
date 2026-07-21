package com.linkagelab.kamasvalidator

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(
    fragmentActivity: FragmentActivity,
    private val title: String
) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (title) {
            "적절한 대체텍스트" -> {
                if (position == 0) AltTextPassFragment()
                else AltTextFailFragment()
            }
            "명도대비" -> {
                if (position == 0) ContrastPassFragment()
                else ContrastFailFragment()
            }
            "명확한 지시사항" -> {
                if (position == 0) InstructionsPassFragment()
                else InstructionsFailFragment()
            }
            "컨트롤 크기와 간격" -> {
                if (position == 0) ControlSizePassFragment()
                else ControlSizeFailFragment()
            }
            else -> {
                // 기본값으로 첫 번째 항목의 프래그먼트 반환
                if (position == 0) AltTextPassFragment()
                else AltTextFailFragment()
            }
        }
    }
}