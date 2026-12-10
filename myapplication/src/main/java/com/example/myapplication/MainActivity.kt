package com.example.myapplication

import androidx.core.widget.doOnTextChanged
import androidx.appcompat.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var dato = findViewById<EditText>(R.id.nombre)
        var aceptar = findViewById<Button>(R.id.aceptar)

        dato.doOnTextChanged { text, start, before, count ->
            if (text.toString().trim().isNullOrEmpty()){
                aceptar.isEnabled=false
            }else{
                aceptar.isEnabled=true
            }
        }

        aceptar.setOnClickListener {
            if(dato.text.toString() != ""){
                AlertDialog.Builder(this).setTitle("Tu Nombre")
                    .setMessage("Tu nombre es: ${dato.text}")
                    .setPositiveButton("Aceptar", null).show()

            }else{
                Toast.makeText(this, "Mensaje vacio", Toast.LENGTH_SHORT).show()
            }
        }
    }
}