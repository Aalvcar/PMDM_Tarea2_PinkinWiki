package dam.pmdm.pinkinwiki

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import dam.pmdm.pinkinwiki.databinding.FragmentDetailsBinding

/**
 * Fragment que muestra los detalles de un Pikmin seleccionado.
 * Obtiene los datos a mostrar a través de los argumentos pasados al fragment.
 */
class DetailsFragment : Fragment() {

    /** Binding para acceder a los elementos de la vista del fragment */
    private lateinit var binding: FragmentDetailsBinding

    /**
     * Infla el layout del fragment y crea el binding.
     *
     * @param inflater Inflater para inflar el layout
     * @param container Contenedor padre del fragment
     * @param savedInstanceState Bundle con estado previo, si existe
     * @return La raíz de la vista inflada
     */
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Se llama después de que la vista ha sido creada.
     * Aquí se obtienen los argumentos pasados al fragment y se asignan
     * a los elementos de la UI (TextViews e ImageView).
     *
     * @param view La vista creada
     * @param savedInstanceState Bundle con estado previo, si existe
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Obtener datos desde los argumentos del fragment
        val titulo = arguments?.getString("titulo")
        val descripcion = arguments?.getString("descripcion")
        val habitat = arguments?.getString("habitat")
        val imageRes = arguments?.getInt("image") ?: R.drawable.redpikmin

        // Asignar valores a los elementos de la UI
        binding.titulo.text = titulo
        binding.descripcion.text = descripcion
        binding.habitat.text = habitat
        binding.image.setImageResource(imageRes)
    }
}
