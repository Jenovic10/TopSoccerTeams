package com.example.topsoccerteams

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Teams from https://footballdatabase.com/ranking/south-africa/1
    // retrieved on 12 April 2026
    val teams = arrayOf<string>("Mamelodi sundowns FC",
        "Orlando Pirates",
        "Bidvest Wits",
        "sekhukhune united fc",
        "stellenbosch",
        "Kaizer Chiefs",
        "AmaZulu FC",
        "Siwelele F.C",
        "Cape Town City FC")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

       // call the method to find the longest name in the array
       var  longestName = getLongestString(teams)
        Log.v("longestName", longestName)

        // get the teams text view
        val teamsTextView = findViewById<TextView>(R.id.teamsTextView)
        // add all the teams to the display string
        var teamsDisplay = ""
        for (team in teams)  {
        teamsDisplay += "$teams[0]\n"


        // set the text of the text view to the string representation of teams
        teamsTextView.text = teamsDisplay





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}