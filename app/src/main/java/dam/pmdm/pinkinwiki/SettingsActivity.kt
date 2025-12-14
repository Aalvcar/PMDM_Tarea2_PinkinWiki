package dam.pmdm.pinkinwiki

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    private lateinit var languageSpinner: Spinner
    private lateinit var themeSpinner: Spinner
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        prefs = getSharedPreferences("app_preferences", Context.MODE_PRIVATE)

        languageSpinner = findViewById(R.id.spinner_language)
        themeSpinner = findViewById(R.id.spinner_theme)

        // Configurar adaptadores
        val languages = arrayOf("Español", "English")
        val themes = arrayOf("Claro", "Oscuro")

        languageSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            languages
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        themeSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, themes).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        // Cargar preferencias actuales
        languageSpinner.setSelection(prefs.getInt("language", 0))
        themeSpinner.setSelection(prefs.getInt("theme", 0))

        // Guardar cambios al seleccionar
        languageSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                prefs.edit().putInt("language", position).apply()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        themeSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                prefs.edit().putInt("theme", position).apply()
                // Cambiar tema de la app en tiempo real si quieres
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

    }
}
