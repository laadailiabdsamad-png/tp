package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
data class Section(val img: Int, val titre: String, val description: String)

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.list_view)

        val sections = listOf(
            Section(R.drawable.ic_launcher1, "Emploi de temps", "Consulter l'emploi de temps de séance des travaux."),
            Section(R.drawable.ic_launcher2, "Cours", "Lire les cours déjà disponibles sur la plate-forme."),
            Section(R.drawable.ic_launcher3, "Exercices", "S'entraîner en corrigeant les exercices disponibles."),
            Section(R.drawable.ic_launcher4, "Evaluation", "Consulter les évaluations en cours et les évaluations passées."),
            Section(R.drawable.ic_launcher5, "Discussion", "Discuter sur les cours avec les autres apprenants et l'enseignant.")
        )

        val listView = findViewById<ListView>(R.id.user_list)

        listView.adapter = object : ArrayAdapter<Section>(this, 0, sections) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = convertView ?: layoutInflater.inflate(R.layout.list_activity, parent, false)
                val s = sections[position]
                view.findViewById<ImageView>(R.id.imgSection1).setImageResource(s.img)
                view.findViewById<ImageView>(R.id.imgSection2).setImageResource(s.img)
                view.findViewById<ImageView>(R.id.imgSection3).setImageResource(s.img)
                view.findViewById<ImageView>(R.id.imgSection4).setImageResource(s.img)
                view.findViewById<ImageView>(R.id.imgSection5).setImageResource(s.img)
                view.findViewById<TextView>(R.id.tvTitre1).text = s.titre
                view.findViewById<TextView>(R.id.tvTitre2).text = s.titre
                view.findViewById<TextView>(R.id.tvTitre3).text = s.titre
                view.findViewById<TextView>(R.id.tvTitre4).text = s.titre
                view.findViewById<TextView>(R.id.tvTitre5).text = s.titre
                view.findViewById<TextView>(R.id.tvDescription1).text = s.description
                view.findViewById<TextView>(R.id.tvDescription2).text = s.description
                view.findViewById<TextView>(R.id.tvDescription3).text = s.description
                view.findViewById<TextView>(R.id.tvDescription4).text = s.description
                view.findViewById<TextView>(R.id.tvDescription5).text = s.description
                return view
            }
        }
    }
}