package com.example.guardardatos

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.content.edit
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    //clave
    private val key = "datos"




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }
    //funcion para guardar los datos
    fun save(view: View){
        //vinculo las vistas
        val txt_nomnbre=findViewById<TextView>(R.id.txt_name)
        val txt_apellido=findViewById<TextView>(R.id.txt_apellido)

        val pref = getSharedPreferences(key, Context.MODE_PRIVATE)
        pref.edit(commit = true) {
            putString("nombre", txt_nomnbre.text.toString())
            putString("apellido", txt_apellido.text.toString())
        }
        Toast.makeText(this, "Datos Guardados", Toast.LENGTH_SHORT).show()

    }
    //funcion para recuperar
    fun get(view: View){
        //val preferences
        val pref =getSharedPreferences(key, Context.MODE_PRIVATE)
        val nombre = pref.getString("nombre","No hay datos")
        val apellido = pref.getString("apellido","No hay datos")
        //mostrar saludo
        Toast.makeText(this, "Bienvenido $nombre $apellido", Toast.LENGTH_SHORT).show()
    }

    //funcion para eliminar los datos
    fun delete (view: View){
        val pref =getSharedPreferences(key, Context.MODE_PRIVATE)
        pref.edit{
            remove("001")
            remove("002")
        }
        Toast.makeText(this,"Datos Eliminados", Toast.LENGTH_SHORT).show()
    }
}