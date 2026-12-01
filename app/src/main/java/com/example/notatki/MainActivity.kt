package com.example.notatki

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.ListViewCompat

// class Note(val title: String = "note title", val contents: String = "lorem ipsum dolor sit amet")
// not necessary because of hacky "insert both fields as one string with newline in-between" approach

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val notesListView = findViewById<ListView>(R.id.notesListView)
        val noteTitleEditText = findViewById<EditText>(R.id.noteTitleEditText)
        val noteContentsEditText = findViewById<EditText>(R.id.noteContentsEditText)
        val submitButton = findViewById<Button>(R.id.AddNoteButton)

        val notes = mutableListOf("tenis\nGra z Ewą w poniedziałek")

        val listViewAdapter: ArrayAdapter<String> = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            notes
        )

        notesListView.adapter = listViewAdapter

        submitButton.setOnClickListener {
            val noteTitle = noteTitleEditText.text.toString()
            val noteContents = noteContentsEditText.text.toString()

            notes.add("$noteTitle\n$noteContents")
            listViewAdapter.notifyDataSetChanged()
        }
    }
}