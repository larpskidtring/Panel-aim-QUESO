package com.nexus.panel

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*
import android.graphics.drawable.Drawable

class MainActivity : Activity() {
    private var aimOn = false
    private var speedOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(22, 24, 22, 24)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(10,12,18), Color.rgb(34,24,38), Color.rgb(12,14,20))
            ).apply { cornerRadius = 28f }
        }

        val title = TextView(this).apply {
            text = "NEXUS  •  CONTROL PANEL"
            setTextColor(Color.WHITE); textSize = 21f; gravity = Gravity.CENTER
            setPadding(0, 0, 0, 12)
        }
        root.addView(title)

        val photo = ImageView(this).apply {
            setImageResource(R.drawable.cat_bg)
            scaleType = ImageView.ScaleType.CENTER_CROP
            clipToOutline = true
            background = rounded(Color.DKGRAY, 18f)
        }
        root.addView(photo, LinearLayout.LayoutParams(-1, 190).apply { bottomMargin = 16 })

        val status = TextView(this).apply {
            text = "ESTADO: PANEL LOCAL"
            setTextColor(Color.rgb(170,220,190)); textSize = 13f; gravity = Gravity.CENTER
            setPadding(0, 0, 0, 14)
        }
        root.addView(status)

        val aimButton = makeButton("AIM  •  OFF")
        val speedButton = makeButton("SPEED  •  OFF")
        root.addView(aimButton, LinearLayout.LayoutParams(-1, 54).apply { bottomMargin = 10 })
        root.addView(speedButton, LinearLayout.LayoutParams(-1, 54).apply { bottomMargin = 16 })

        val label = TextView(this).apply {
            text = "Velocidad de interfaz: 1.0x"
            setTextColor(Color.WHITE); textSize = 15f; gravity = Gravity.CENTER
        }
        root.addView(label)
        val slider = SeekBar(this).apply { max = 20; progress = 0 }
        root.addView(slider, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 12 })
        slider.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                label.text = "Velocidad de interfaz: %.1fx".format(1f + progress / 10f)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        val note = TextView(this).apply {
            text = "Panel independiente • Los controles solo cambian el estado visual de esta app."
            setTextColor(Color.LTGRAY); textSize = 12f; gravity = Gravity.CENTER
        }
        root.addView(note)

        aimButton.setOnClickListener {
            aimOn = !aimOn
            aimButton.text = if (aimOn) "AIM  •  ON" else "AIM  •  OFF"
            aimButton.background = rounded(if (aimOn) Color.rgb(65,135,95) else Color.rgb(48,52,64), 14f)
            status.text = "ESTADO: AIM " + if (aimOn) "ACTIVADO (UI)" else "DESACTIVADO"
        }
        speedButton.setOnClickListener {
            speedOn = !speedOn
            speedButton.text = if (speedOn) "SPEED  •  ON" else "SPEED  •  OFF"
            speedButton.background = rounded(if (speedOn) Color.rgb(65,135,95) else Color.rgb(48,52,64), 14f)
            status.text = "ESTADO: SPEED " + if (speedOn) "ACTIVADO (UI)" else "DESACTIVADO"
        }
        setContentView(root)
    }

    private fun makeButton(textValue: String) = Button(this).apply {
        text = textValue; textSize = 16f; setTextColor(Color.WHITE)
        background = rounded(Color.rgb(48,52,64), 14f)
        isAllCaps = false
    }
    private fun rounded(color: Int, radius: Float): Drawable =
        GradientDrawable().apply { setColor(color); cornerRadius = radius }
}
