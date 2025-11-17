package com.example.viratkohliphotoapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var currentSetId = 0
    lateinit var image: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val next = findViewById<ImageButton>(R.id.btnnext)
        val prev = findViewById<ImageButton>(R.id.btnprev)
        next.setOnClickListener {
            OFF(currentSetId)
            currentSetId = (4 + currentSetId + 1) % 4
            ON(currentSetId)

        }
       
        

        prev.setOnClickListener {
            OFF(currentSetId)
            currentSetId = (4 + currentSetId - 1) % 4
            ON(currentSetId)

        }
    }
    fun ON(currentSetId: Int){
        onImage(currentSetId)
        onText(currentSetId)
    }
    fun OFF(currentSetId: Int){
        offImage(currentSetId)
        offText(currentSetId)
    }
    fun onText(currentSetId: Int){
        var CurrentdescString="desc${currentSetId}"
        var CurrentdescId=resources.getIdentifier(CurrentdescString,"id",packageName)
        var desc=findViewById<TextView>(CurrentdescId)
        desc.alpha=1f
    }
    fun offText(currentSetId: Int){
        var CurrentdescString="desc${currentSetId}"
        var currentdescId=resources.getIdentifier(CurrentdescString,"id",packageName)
        var desc=findViewById<TextView>(currentdescId)
        desc.alpha=0f
    }
    fun offImage(currentSetId: Int){
        var CurrentImageIdString = "pic${currentSetId}"
        var CurrentImageId = resources.getIdentifier(CurrentImageIdString, "id", packageName)
        image = findViewById(CurrentImageId)
        image.alpha = 0f
    }
    fun onImage(currentSetId: Int){
        var CurrentImageIdString = "pic${currentSetId}"
        var CurrentImageId = resources.getIdentifier(CurrentImageIdString, "id", packageName)
        image = findViewById(CurrentImageId)
        image.alpha = 1f
    }
}



