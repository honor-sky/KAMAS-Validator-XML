package com.linkagelab.kamasvalidator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class AltTextPassFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_alt_text_pass, container, false)

        // ID가 img_button_24_size_fail인 버튼을 찾아 유형 정보를 포함한 대체 텍스트 설정
        val clickableTextView1 = view.findViewById<TextView>(R.id.clickableTextView1)
        val clickableTextView2 = view.findViewById<TextView>(R.id.clickableTextView2)
        val clickableTextView3 = view.findViewById<TextView>(R.id.clickableTextView3)

        val layoutHasContentDesc = view.findViewById<LinearLayout>(R.id.layout_button_48_alt_pass_layoutHasContentDesc)
        val imgViewHasContentDesc2 = view.findViewById<ImageView>(R.id.layout_button_48_alt_pass_imgviewHasContentDesc)
        val layoutImgTextBtn = view.findViewById<LinearLayout>(R.id.layout_button_withText_48_alt_pass)
        val imgViewBtn = view.findViewById<ImageView>(R.id.imgViewBtn)


        clickableTextView1?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name
            }
        }

        clickableTextView1.setOnClickListener {
            Toast.makeText(requireContext(), "첫번째 텍스트를 클릭했습니다.", Toast.LENGTH_SHORT).show()
        }

        clickableTextView2?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name

                info.isClickable = true
            }
        }

        clickableTextView2.setOnClickListener {
            Toast.makeText(requireContext(), "두번째 텍스트를 클릭했습니다.", Toast.LENGTH_SHORT).show()
        }


        clickableTextView3?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name

                info.isClickable = true
            }
        }

        clickableTextView3.setOnClickListener {
            Toast.makeText(requireContext(), "세번째 텍스트를 클릭했습니다.", Toast.LENGTH_SHORT).show()
        }


        layoutHasContentDesc?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name
            }
        }

        imgViewHasContentDesc2?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name
            }
        }

        layoutImgTextBtn?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name
            }
        }

        imgViewBtn.setOnClickListener {
            Toast.makeText(requireContext(), "이미지를 클릭했습니다.", Toast.LENGTH_SHORT).show()
        }

        return view

    }
}