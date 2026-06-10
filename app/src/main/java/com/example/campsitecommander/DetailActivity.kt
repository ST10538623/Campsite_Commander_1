package com.example.campsitecommander

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.w3c.dom.Comment

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val items = intent.getStringArrayListExtra("items")
        val category = intent.getStringArrayListExtra("category")
        val Quanity = intent.getStringArrayListExtra("Quantity")
        val Comment = intent.getStringArrayListExtra("Comments")

        val txtResults = findViewById<TextView>(R.id.txtResults)
        val txtAverage = findViewById<TextView>(R.id.txtAverage)
        val txtHighest = findViewById<TextView>(R.id.txtHighest)
        val txtLowest = findViewById<TextView>(R.id.txtLowest)
        val btnBack = findViewById<_root_ide_package_.android.widget.Buttonn>(R.id.btnBack)

        var output = ""
        if (items !=null && category !=null && Quanity != null && Comment)
            for (i in items.indices) {
                output+= "Items": ${items [i]}/n" +
            }
}