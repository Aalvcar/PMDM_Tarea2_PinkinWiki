package dam.pmdm.pinkinwiki

import android.content.Context
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController
import dam.pmdm.pinkinwiki.databinding.ActivityMainBinding
import java.util.Locale

/**
 * Actividad principal de la aplicación.
 * Gestiona la barra de herramientas, el tema oscuro/claro y la navegación entre fragments.
 * También aplica el idioma guardado en las preferencias compartidas.
 */
class MainActivity : AppCompatActivity() {

    /** Binding para acceder a los elementos de la UI */
    private lateinit var binding: ActivityMainBinding

    /**
     * Se llama al crear la actividad.
     * Aplica idioma y tema guardados, infla la vista, configura Toolbar y navegación.
     *
     * @param savedInstanceState Bundle con estado previo, si existe
     */
    override fun onCreate(savedInstanceState: Bundle?) {

        // Aplicar idioma guardado antes de inflar la UI
        applySavedLanguage()

        // Aplicar tema oscuro/claro según preferencias
        val prefs = getSharedPreferences("app_preferences", Context.MODE_PRIVATE)
        val darkMode = prefs.getBoolean("dark_mode", false)
        AppCompatDelegate.setDefaultNightMode(
            if (darkMode) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )

        super.onCreate(savedInstanceState)

        // Inflar layout usando ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge() // Ajustar a pantalla completa
        setContentView(binding.root)

        // Configurar Toolbar como ActionBar
        setSupportActionBar(binding.toolbar)

        // Configurar navegación con NavController
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        setupActionBarWithNavController(navController)

        // Ajustar padding para evitar solapamiento con barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * Muestra un diálogo "Acerca de" con información de la app.
     */
    private fun showAboutDialog() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.acerca_de))
            .setMessage(getString(R.string.mensaje_about))
            .setIcon(R.mipmap.ic_launcher)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    /**
     * Infla el menú de opciones.
     *
     * @param menu Menú a inflar
     * @return true si se infló correctamente
     */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.manu_main, menu)
        return true
    }

    /**
     * Maneja la selección de elementos del menú.
     *
     * @param item Elemento seleccionado
     * @return true si se manejó la acción
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            R.id.action_about -> {
                showAboutDialog()
                true
            }

            R.id.action_settings -> {
                val navHostFragment =
                    supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
                navHostFragment.navController.navigate(R.id.settingsFragment)
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    /**
     * Maneja la acción de "Up" en la barra de navegación.
     *
     * @return true si se pudo navegar hacia atrás
     */
    override fun onSupportNavigateUp(): Boolean {
        val navController =
            (supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment)
                .navController
        return navController.navigateUp() || super.onSupportNavigateUp()
    }

    /**
     * Aplica el idioma guardado en SharedPreferences.
     * Español por defecto, inglés si se seleccionó previamente.
     */
    private fun applySavedLanguage() {
        val prefs = getSharedPreferences("app_preferences", Context.MODE_PRIVATE)
        val languagePos = prefs.getInt("language", 0) // 0 = Español por defecto

        val locale = if (languagePos == 0) Locale("es") else Locale("en")
        Locale.setDefault(locale)

        val config = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }
}
