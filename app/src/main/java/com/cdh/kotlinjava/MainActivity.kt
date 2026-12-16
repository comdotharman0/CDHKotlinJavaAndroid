package com.cdh.kotlinjava

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import com.cdh.core.ComputeEngine

class MainActivity : Activity() {
    private val engine = ComputeEngine()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundColor(Color.parseColor("#0F172A"))
            val pad = UiFactory.dp(this@MainActivity, 24)
            setPadding(pad, pad, pad, pad)
        }

        val titleView = UiFactory.createTitle(this, "CDHKotlinJavaAndroid")
        val outputView = UiFactory.createOutputBox(this, "Ready. Tap Compute to invoke :core-lib.")
        val computeBtn = UiFactory.createActionButton(this, "Compute Next Step", "#2563EB")
        val resetBtn = UiFactory.createActionButton(this, "Reset Engine", "#475569")

        computeBtn.setOnClickListener {
            outputView.text = engine.nextComputation()
        }

        resetBtn.setOnClickListener {
            outputView.text = engine.reset()
        }

        root.addView(titleView)
        root.addView(outputView)
        root.addView(computeBtn)
        root.addView(resetBtn)

        setContentView(root)
    }
}
