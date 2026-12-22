package com.beanie.patcher

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = TextView(this)
        title.text = "BeaniePatcherV1"
        title.textSize = 28f
        title.setPadding(30, 50, 30, 30)

        setContentView(title)
    }
}
