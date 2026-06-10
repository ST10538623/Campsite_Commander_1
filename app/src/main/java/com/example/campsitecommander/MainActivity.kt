package com.example.campsitecommander

import android.app.DownloadManager
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Comment
import java.util.Locale
import java.util.Locale.Category

class MainActivity : AppCompatActivity() {

    private val items = ArrayList<String>()
    private val categories = ArrayList<String>()
    private val Quantities = ArrayList<String>()
    private val Comments = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtItem = findViewById<EditText>(R.id.edtItem)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComment = findViewById<EditText>(R.id.edtComments)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnView = findViewById<Button>(R.id.btnView)

        btnAdd.setOnClickListener {
            addData(edtItem, edtCategory, edtQuantity, edtComment)
        }
        btnClear.setOnClickListener {
            clearData(edtItem, edtCategory, edtQuantity, edtComment)
        }
        btnView.setOnClickListener {
            navigateToDetails()
        }
    }

    private fun addData(edtItem: EditText, edtCategory: EditText, edtQuantity: EditText, edtComment: EditText) {

        if (edtItem.text.isEmpty() || edtCategory.text.isEmpty() || edtQuantity.text.isEmpty() || edtComment.text.isEmpty() {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show() ,
                return
        }

        try{
            items.add(edtItem.text.toString())
            categories.add(edtCategory.text.toString())
            Quantities.add(edtQuantity.text.toString())
            Comments.add(edtComment.text.toString()))

            Toast.makeText(this, "Data added successfully", Toast.LENGTH_SHORT).show()

            clearInputFields(edtItem, edtCategory, edtQuantity, edtComment)

        }  catch (e: NumberFormatException) {

            Toast.makeText(this, "Please enter valid number for Quantity", Toast.LENGTH_SHORT).show()
        }
    }

    private fun clearData(edtItem: EditText, edtCategory: EditText, edtQuantity: EditText, edtComment: EditText) {
        edtItem.text.clear()
        edtCategory.text.clear()
        edtQuantity.text.clear()
        edtComment.text.clear()
    }

    private fun clearInputFields(edtItem: EditText, edtCategory: EditText, edtQuantity: EditText, edtComment: EditText) {
        edtItem.text.clear()
        edtCategory.text.clear()
        edtQuantity.text.clear()
        edtComment.text.clear()
    }

    private fun intent(
        value: MainActivity,
        java: Class<DetailActivity>
    ) {
    }

    private fun navigateToDetails() {
        if (items.isEmpty()) {
            Toast.makeText(this, "No Data avaiable to view. Please add data first",
                return
        }
        val intent = intent (this , DetailActivity::class.java)

        intent.putStringArrayListExtra("Items",items)
        intent.putStringArrayListExtra("Category", categories)
        intent.putStringArrayListExtra("Quantity", Quantities)
        intent.putStringArrayListExtra("Comment",Comments)
        startActivity(intent)
    }
}

