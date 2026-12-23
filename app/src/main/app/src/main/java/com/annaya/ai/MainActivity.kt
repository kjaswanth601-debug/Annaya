
package com.annaya.ai

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(12, 18, 35))

        val title = TextView(this)
        title.text = "ANNAYA AI"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Your Personal AI Assistant"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val input = EditText(this)
        input.hint = "Ask ANNAYA anything..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)

        val button = Button(this)
        button.text = "Talk to ANNAYA"

        val response = TextView(this)
        response.text = "Hello! I am ANNAYA. How can I help you?"
        response.textSize = 18f
        response.setTextColor(Color.WHITE)
        response.gravity = Gravity.CENTER

        button.setOnClickListener {
            val question = input.text.toString()
            response.text = if (question.isNotBlank()) {
                "You said: $question\n\nAI connection coming soon!"
            } else {
                "Please type something first."
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(input)
        layout.addView(button)
        layout.addView(response)

        setContentView(layout)
    }
}
