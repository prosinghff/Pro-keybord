package com.prosinghff.prokeyboard

import android.graphics.Color
import android.inputmethodservice.InputMethodService
import android.view.Gravity
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout

class ProKeyboardService : InputMethodService() {

    override fun onCreateInputView(): View {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#18181B"))
            setPadding(12, 16, 12, 16)
        }

        val keyRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }

        val customKeys = listOf("अ", "आ", "इ", "ई", "क", "ख", "ग", "घ")
        for (item in customKeys) {
            val btn = Button(this).apply {
                text = item
                textSize = 14f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.parseColor("#27272A"))
                val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                params.setMargins(4, 4, 4, 4)
                layoutParams = params
                setOnClickListener {
                    val ic: InputConnection? = currentInputConnection
                    ic?.commitText(item, 1)
                }
            }
            keyRow.addView(btn)
        }

        val actionRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }

        val spaceBtn = Button(this).apply {
            text = "Space"
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 2f).apply {
                setMargins(4, 8, 4, 4)
            }
            setOnClickListener {
                currentInputConnection?.commitText(" ", 1)
            }
        }

        val delBtn = Button(this).apply {
            text = "DEL"
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f).apply {
                setMargins(4, 8, 4, 4)
            }
            setOnClickListener {
                currentInputConnection?.deleteSurroundingText(1, 0)
            }
        }

        actionRow.addView(spaceBtn)
        actionRow.addView(delBtn)

        container.addView(keyRow)
        container.addView(actionRow)
        return container
    }
}
