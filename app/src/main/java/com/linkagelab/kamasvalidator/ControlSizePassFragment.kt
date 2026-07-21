package com.linkagelab.kamasvalidator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Button
import android.widget.LinearLayout
import androidx.fragment.app.Fragment

class ControlSizePassFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_control_size_pass, container, false)

        // ID가 img_button_24_size_fail인 버튼을 찾아 유형 정보를 포함한 대체 텍스트 설정
        val layoutBtn48 = view.findViewById<LinearLayout>(R.id.layout_button_48_size_pass)
        val layoutBtn24 = view.findViewById<LinearLayout>(R.id.layout_button_24_size_pass)

        layoutBtn48?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                // 2. 유형정보 변경 (실제로는 ImageButton이지만 "버튼"으로 읽어주도록 설정)
                info.className = Button::class.java.name

            }
        }

        layoutBtn24?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                // 2. 유형정보 변경 (실제로는 ImageButton이지만 "버튼"으로 읽어주도록 설정)
                info.className = Button::class.java.name

            }
        }

        return view

    }
}