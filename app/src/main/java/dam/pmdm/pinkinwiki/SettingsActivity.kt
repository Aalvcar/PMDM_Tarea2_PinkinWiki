package dam.pmdm.pinkinwiki

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Switch
import androidx.fragment.app.Fragment
import androidx.appcompat.app.AppCompatDelegate

/**
 * Fragmento que permite al usuario cambiar el idioma y el tema (claro/oscuro) de la aplicación.
 *
 * - El idioma se guarda en SharedPreferences y no depende del idioma del sistema.
 * - El tema se guarda en SharedPreferences y se aplica mediante AppCompatDelegate.
 */
class SettingsFragment : Fragment() {

    private lateinit var languageSpinner: Spinner
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    private lateinit var themeSwitch: Switch

    private val prefsName = "app_preferences"
    private val KEY_LANGUAGE = "language"
    private val KEY_DARK_MODE = "dark_mode"

    /**
     * Se ejecuta al crear el fragmento.
     * Aplica el tema guardado antes de inflar la UI.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applySavedTheme()
    }

    /**
     * Infla la vista del fragmento y configura los elementos UI.
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        languageSpinner = view.findViewById(R.id.spinner_language)
        themeSwitch = view.findViewById(R.id.switch_theme)

        setupLanguageSpinner()
        setupThemeSwitch()

        return view
    }

    // ======================= IDIOMA =======================

    /**
     * Configura el Spinner de idiomas y carga el idioma guardado en SharedPreferences.
     */
    private fun setupLanguageSpinner() {
        val prefs = requireContext().getSharedPreferences(prefsName, Context.MODE_PRIVATE)

        val languages = arrayOf(
            getString(R.string.language_spanish),
            getString(R.string.language_english)
        )

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            languages
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        languageSpinner.adapter = adapter

        languageSpinner.setSelection(prefs.getInt(KEY_LANGUAGE, 0))

        languageSpinner.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {

                /**
                 * Se ejecuta al seleccionar un idioma del Spinner.
                 * Guarda la selección y reinicia la actividad para aplicar el cambio.
                 */
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    if (prefs.getInt(KEY_LANGUAGE, 0) != position) {
                        prefs.edit().putInt(KEY_LANGUAGE, position).apply()
                        requireActivity().recreate()
                    }
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            }
    }

    // ======================= TEMA =======================

    /**
     * Aplica el tema oscuro o claro según el valor guardado en SharedPreferences.
     */
    private fun applySavedTheme() {
        val prefs = requireContext().getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val isDark = prefs.getBoolean(KEY_DARK_MODE, false)

        AppCompatDelegate.setDefaultNightMode(
            if (isDark)
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )
    }

    /**
     * Configura el Switch de tema, mostrando el estado actual y permitiendo cambiar entre claro/oscuro.
     */
    private fun setupThemeSwitch() {
        val prefs = requireContext().getSharedPreferences(prefsName, Context.MODE_PRIVATE)

        val isDark = prefs.getBoolean(KEY_DARK_MODE, false)
        themeSwitch.isChecked = isDark
        updateThemeSwitchText(isDark)

        themeSwitch.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean(KEY_DARK_MODE, checked).apply()
            updateThemeSwitchText(checked)

            AppCompatDelegate.setDefaultNightMode(
                if (checked)
                    AppCompatDelegate.MODE_NIGHT_YES
                else
                    AppCompatDelegate.MODE_NIGHT_NO
            )
        }
    }

    /**
     * Actualiza el texto del Switch según el tema seleccionado.
     *
     * @param isDark true si el tema actual es oscuro, false si es claro
     */
    private fun updateThemeSwitchText(isDark: Boolean) {
        themeSwitch.text = getString(
            if (isDark) R.string.theme_dark
            else R.string.theme_light
        )
    }
}
