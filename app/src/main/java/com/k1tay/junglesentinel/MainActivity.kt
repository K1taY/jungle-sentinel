package com.k1tay.junglesentinel

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.graphics.Typeface
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val notes by lazy { getSharedPreferences("training_notes", MODE_PRIVATE) }
    private val fields = linkedMapOf<String, EditText>()
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(24))
        }

        val scrollView = ScrollView(this).apply {
            isFillViewport = true
            addView(content)
        }
        setContentView(scrollView)

        addHeading("Jungle Sentinel", 26f)
        addText("A private, offline-first space for jungle study and match reflection.")
        addText("Use these notes for planning and review outside live matches. No game data is collected.")

        addHeading("Draft study", 20f)
        addField("hero", "Your jungle pick", "Record the hero you plan to practice", false)
        addField("draft", "Draft observations", "Manually note team composition, matchup questions, or a plan to review", true)

        addHeading("Post-match reflection", 20f)
        addField("reflection", "What went well / what to improve", "Write your own observations after the match", true)
        addField("next_drill", "Next practice focus", "Choose one skill to work on in a later practice session", true)

        val saveButton = Button(this).apply {
            text = "Save notes on this device"
            setOnClickListener {
                notes.edit().apply {
                    fields.forEach { (key, field) -> putString(key, field.text.toString()) }
                }.apply()
                Toast.makeText(this@MainActivity, "Notes saved locally", Toast.LENGTH_SHORT).show()
            }
        }
        content.addView(saveButton, fullWidthParams())
    }

    private fun addHeading(text: String, size: Float) {
        val heading = TextView(this).apply {
            this.text = text
            textSize = size
            setTypeface(typeface, Typeface.BOLD)
        }
        val params = fullWidthParams().apply {
            topMargin = dp(18)
            bottomMargin = dp(8)
        }
        content.addView(heading, params)
    }

    private fun addText(text: String) {
        val view = TextView(this).apply {
            this.text = text
            textSize = 15f
        }
        content.addView(view, fullWidthParams().apply { bottomMargin = dp(8) })
    }

    private fun addField(key: String, label: String, hint: String, multiline: Boolean) {
        val labelView = TextView(this).apply {
            text = label
            textSize = 14f
            setTypeface(typeface, Typeface.BOLD)
        }
        content.addView(labelView, fullWidthParams().apply { topMargin = dp(8) })

        val field = EditText(this).apply {
            this.hint = hint
            setText(notes.getString(key, ""))
            inputType = if (multiline) {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE or
                    InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            } else {
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            }
            if (multiline) minLines = 3
        }
        fields[key] = field
        content.addView(field, fullWidthParams().apply { bottomMargin = dp(8) })
    }

    private fun fullWidthParams() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
