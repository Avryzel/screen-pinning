package com.example.screenpinning

import android.annotation.SuppressLint
import android.app.ActivityManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    @RequiresApi(Build.VERSION_CODES.M)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val infoText = findViewById<TextView>(R.id.infoText)
        val pinButton = findViewById<Button>(R.id.pinButton)

        infoText.text = "Tap the button to start screen pinning.\n" +
                "On Android 8, the system should show a confirmation dialog."

        pinButton.setOnClickListener {
            val am = getSystemService(ACTIVITY_SERVICE) as ActivityManager

            if (am.lockTaskModeState == ActivityManager.LOCK_TASK_MODE_NONE) {
                try {
                    startLockTask()
                    Toast.makeText(
                        this,
                        "Requested screen pinning. Accept the system dialog.",
                        Toast.LENGTH_SHORT
                    ).show()
                } catch (e: IllegalStateException) {
                    Toast.makeText(
                        this,
                        "Failed to start lock task: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } else {
                Toast.makeText(
                    this,
                    "Already in lock task / pinned mode.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}