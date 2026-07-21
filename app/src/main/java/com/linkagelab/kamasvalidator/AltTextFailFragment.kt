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

class AltTextFailFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_alt_text_fail, container, false)

        val clickableTextView1 = view.findViewById<TextView>(R.id.clickableTextView1)

        val layoutBtnNoContent = view.findViewById<LinearLayout>(R.id.layout_button_48_alt_pass_layoutNoContentDesc)
        val layoutBtnNoRole = view.findViewById<LinearLayout>(R.id.layout_button_48_alt_pass_layoutNoRole)

        clickableTextView1.setOnClickListener {
            Toast.makeText(requireContext(), "첫번째 텍스트를 클릭했습니다.", Toast.LENGTH_SHORT).show()
        }

        layoutBtnNoContent?.accessibilityDelegate = object : View.AccessibilityDelegate() {
            override fun onInitializeAccessibilityNodeInfo(
                host: View,
                info: AccessibilityNodeInfo
            ) {
                super.onInitializeAccessibilityNodeInfo(host, info)

                info.className = Button::class.java.name
            }
        }




        return view
    }
}