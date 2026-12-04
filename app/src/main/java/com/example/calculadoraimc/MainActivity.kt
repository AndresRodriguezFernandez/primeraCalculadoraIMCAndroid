package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadoraimc.databinding.ActivityMainBinding
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //inicializar el binding
    private lateinit var binding:ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnCalcular.setOnClickListener {
            val peso = binding.peso.text.toString().toDoubleOrNull()?:-1.0
            val altura = binding.altura.text.toString().toDoubleOrNull()?:-1.0

            if (peso > 0.0 && altura > 0.0){
                val imc = peso / (altura*altura)
                binding.textView.text="El IMC es: %.2f".format(imc)
            }else{
                binding.textView.text = "Los datos no osn correctos."
            }
        }

        binding.btnBorrar.setOnClickListener {
            binding.altura.text.clear()
            binding.peso.text.clear()
            binding.textView.text = ""
        }
    }
}