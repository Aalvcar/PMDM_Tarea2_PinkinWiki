package dam.pmdm.pinkinwiki

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.google.gson.reflect.TypeToken
import com.google.gson.Gson
import dam.pmdm.pinkinwiki.databinding.FragmentListBinding
import java.util.Locale

/**
 * Fragment que muestra la lista de Pikmin en un RecyclerView.
 * Los datos se cargan desde un archivo JSON en raw según el idioma.
 * Al seleccionar un Pikmin, se muestra un Toast y se navega al DetailsFragment.
 */
class ListFragment : Fragment() {

    /** Binding para acceder a los elementos de la UI del fragment */
    private lateinit var binding: FragmentListBinding

    // Variable para controlar si se mostró el Snackbar
    private var messageShown = false

    /**
     * Infla el layout del fragment y crea el binding.
     *
     * @param inflater Inflater para inflar la vista
     * @param container Contenedor padre del fragment
     * @param savedInstanceState Bundle con estado previo, si existe
     * @return La raíz de la vista inflada
     */
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Se llama después de que la vista ha sido creada.
     * Aquí se configura el RecyclerView con GridLayout y el adapter,
     * se carga la lista de Pikmin desde JSON y se define la acción al seleccionar un item.
     *
     * @param view La vista creada
     * @param savedInstanceState Bundle con estado previo, si existe
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configurar RecyclerView con layout de 3 columnas
        binding.pikminRecyclerview.layoutManager = GridLayoutManager(requireContext(), 3)

        // Cargar la lista de Pikmin y asignar el adapter
        val pikminList = loadPikminJson()
        binding.pikminRecyclerview.adapter = MyAdapter(pikminList) { selectedCharacter ->
            // Mostrar un mensaje al seleccionar un Pikmin
            Toast.makeText(
                requireContext(),
                "${getString(R.string.mensaje_alert)} ${selectedCharacter.titulo}",
                Toast.LENGTH_SHORT
            ).show()

            // Preparar bundle con los datos del Pikmin y navegar a DetailsFragment
            val bundle = Bundle().apply {
                putString("titulo", selectedCharacter.titulo)
                putString("descripcion", selectedCharacter.descripcion)
                putString("habitat", selectedCharacter.habitat)
                putInt("image", selectedCharacter.getImage())
            }
            findNavController().navigate(R.id.detailsFragment, bundle)
        }
        // Llamar al metodo privado que muestra el Snackbar
        showWelcomeSnackbarOnce()
    }

    /**
     * Funcion que muestra el mensaje de bienvenida de la app, controlada por un boolean
     * para que solo se muestre la primera vez.
     *
     s*/
    private fun showWelcomeSnackbarOnce() {
        if (!messageShown) {
            Snackbar.make(
                binding.pikminRecyclerview,
                getString(R.string.mensaje_snackBar),
                Snackbar.LENGTH_LONG
            ).show()

            messageShown = true // marcocomo mostrado
        }
    }

    /**
     * Carga el archivo JSON de Pikmin desde res/raw según el idioma.
     *
     * @return Lista de objetos CharacterPikmin
     */
    private fun loadPikminJson(): List<CharacterPikmin> {
        val lang = Locale.getDefault().language
        val rawId = if (lang == "en") R.raw.pikmin_en else R.raw.pikmin_es

        val inputStream = resources.openRawResource(rawId)
        val jsonString = inputStream.bufferedReader().use { it.readText() }

        val listType = object : TypeToken<List<CharacterPikmin>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }
}
