package com.example.defaultalertdialog

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        val defaultBtn = findViewById<Button>(R.id.defaultAlertDialogButton)

        defaultBtn.setOnClickListener {
            val dialog = AlertDialog.Builder(this)

            dialog.setTitle("Delete File")
            dialog.setMessage("Do you wanna delete this file")
            dialog.setIcon(R.drawable.baseline_delete_forever_24)

            dialog.setPositiveButton("YES"){dialogInterface,which ->
                Toast.makeText(this, "Clicked Yes", Toast.LENGTH_SHORT).show()
            }

            dialog.setNegativeButton("NO"){dialogInterface,which ->
                Toast.makeText(this, "Clicked No", Toast.LENGTH_SHORT).show()
            }

            dialog.setNeutralButton("CANCEL"){dialogInterface,which ->
                Toast.makeText(this, "Clicked Cancel", Toast.LENGTH_SHORT).show()
            }

            val alertDialog : AlertDialog = dialog.create()
            alertDialog.setCancelable(false)
            alertDialog.show()

        }

    }
}