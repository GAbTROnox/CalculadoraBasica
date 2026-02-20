package com.example.calculadorabasica

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNum1 = findViewById<EditText>(R.id.etNUMERO1)
        val etNum2 = findViewById<EditText>(R.id.etNUMERO2)
        val etResultado = findViewById<EditText>(R.id.etRESULTADO)

        val btnSuma = findViewById<Button>(R.id.button5)
        val btnResta = findViewById<Button>(R.id.btnRESTAR)
        val btnMulti = findViewById<Button>(R.id.btnMULTIPLICAR)
        val btnDivi = findViewById<Button>(R.id.btnDIVIDIR)

        // Función principal para calcular
        fun calcular(operacion: String) {
            val input1 = etNum1.text.toString()
            val input2 = etNum2.text.toString()

            // 1. Verificación de campos vacíos
            if (input1.isEmpty() || input2.isEmpty()) {
                Toast.makeText(this, "Error: Debes llenar ambos campos", Toast.LENGTH_SHORT).show()
                return
            }

            try {
                val n1 = input1.toDouble()
                val n2 = input2.toDouble()
                var resultado = 0.0

                when (operacion) {
                    "suma" -> resultado = n1 + n2
                    "resta" -> resultado = n1 - n2
                    "multi" -> resultado = n1 * n2
                    "divi" -> {
                        // 2. Verificación de división por cero
                        if (n1 == 0.0 || n2 == 0.0) {
                            etResultado.setText("") // Limpiamos el resultado previo
                            Toast.makeText(this, "Error: No se puede dividir entre 0", Toast.LENGTH_LONG).show()
                            return // Salimos de la función para no calcular
                        }
                        resultado = n1 / n2
                    }
                }

                // Si todo sale bien, mostramos el resultado
                etResultado.setText(resultado.toString())

            } catch (e: NumberFormatException) {
                // 3. Verificación de que sean solo números
                Toast.makeText(this, "Error: Ingrese solo números válidos", Toast.LENGTH_SHORT).show()
            }
        }

        // Asignar eventos a los botones
        btnSuma.setOnClickListener { calcular("suma") }
        btnResta.setOnClickListener { calcular("resta") }
        btnMulti.setOnClickListener { calcular("multi") }
        btnDivi.setOnClickListener { calcular("divi") }
    }
}