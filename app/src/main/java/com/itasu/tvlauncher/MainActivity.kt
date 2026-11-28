package com.itasu.tvlauncher

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupAppButton(R.id.btnYoutube, "com.google.android.youtube.tv")
        setupAppButton(R.id.btnNetflix, "com.netflix.ninja")
        setupAppButton(R.id.btnSpotify, "com.spotify.tv.android")
    }

    private fun setupAppButton(buttonId: Int, packageName: String) {
        findViewById<Button>(buttonId).setOnClickListener {
            val launchIntent = packageManager.getLeanbackLaunchIntentForPackage(packageName)
                ?: packageManager.getLaunchIntentForPackage(packageName)

            if (launchIntent != null) {
                startActivity(launchIntent)
            } else {
                Toast.makeText(this, "No instalada: $packageName", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
