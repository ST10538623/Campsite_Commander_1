package com.example.campsitecommander

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        
        val startButton = findViewById<Button>(R.id.btnStart)
        val exitButton = findViewById<Button>(R.id.btnExit)
        
        startButton.setOnClickListener { 
            val intent = intent(this, MainActivity::class.java)
                startActivity(intent)

            finish()
        }
        
        exitButton.setOnClickListener { 
           finishAffinity() 
        }
    }
}