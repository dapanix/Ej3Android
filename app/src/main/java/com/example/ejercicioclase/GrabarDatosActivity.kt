package com.example.ejercicioclase

import android.os.Bundle
import android.text.Editable
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejercicioclase.databinding.ActivityGrabarDatosBinding


class GrabarDatosActivity : AppCompatActivity() {

    val archivo="datosAlumno.txt"
    private lateinit var binding: ActivityGrabarDatosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrabarDatosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnGrabarConfirmar.setOnClickListener {
            var error= false
            val dni : String = binding.editTextText3.toString()
            val nombre : String = binding.txtNombre.toString()
            val apellido : String = binding.txtApellido.toString()
            val curso : String = binding.txtCurso.toString()
            val clase : String = binding.txtClase.toString()
            var datos = arrayOf(dni, nombre, apellido, curso, clase)

            for (i in datos){
                if(i.isEmpty()){
                    ErrorFaltanDatos(i)
                    error=true
                }
            }
            if(!error){
                Guardarfichero(datos)
                Toast.makeText(this,"Datos guardados correctamente.",Toast.LENGTH_SHORT).show()
            }
        }

    }
    fun ErrorFaltanDatos(dato : String) {
        Toast.makeText(this,"ERROR: el campo"+dato+" está vacío ",Toast.LENGTH_SHORT).show()
    }
    fun Guardarfichero(datos: Array<String>){
        openFileOutput(archivo, MODE_APPEND).use { output ->
            for (i in datos){
                output.write(i.toByteArray())
                output.write(" ".toByteArray())
            }
            output.write("\n".toByteArray())

        }
    }
}