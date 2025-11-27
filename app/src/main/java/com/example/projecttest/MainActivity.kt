package com.example.projecttest

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    val resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data: Intent? = result.data
        if (data != null) { // Check that we have data returned
            val Question = data.getStringExtra("Question") // 'string1' needs to match the key we used when we put the string in the Intent
            val Reponse = data.getStringExtra("Answer")

            // Log the value of the strings for easier debugging
            Log.i("MainActivity", "string1: $Question")
            Log.i("MainActivity", "string2: $Reponse")

            findViewById<TextView>(R.id.Question).text = Question
            findViewById<TextView>(R.id.Reponse).text = Reponse

        } else {
            Log.i("MainActivity", "Returned null data from AddCardActivity")
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

       val Questiontext = findViewById<TextView>(R.id.Question)
        val AnswerText = findViewById<TextView>(R.id.Reponse)
        val icon = findViewById<ImageView>(R.id.imageView)

        icon.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            resultLauncher.launch(intent)   
        }
        Questiontext.setOnClickListener {Questiontext.visibility = View.INVISIBLE
            AnswerText.visibility = View.VISIBLE }
        AnswerText.setOnClickListener { Questiontext.visibility = View.VISIBLE
        AnswerText.visibility = View.INVISIBLE
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}