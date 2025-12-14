package dam.pmdm.pinkinwiki

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import dam.pmdm.pinkinwiki.databinding.FragmentDetailsBinding

class DetailsFragment : Fragment() {

    private lateinit var binding: FragmentDetailsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val titulo = arguments?.getString("titulo")
        val descripcion = arguments?.getString("descripcion")
        val habitat = arguments?.getString("habitat")

        binding.titulo.text = arguments?.getString("titulo")
        binding.descripcion.text = arguments?.getString("descripcion")
        binding.habitat.text = arguments?.getString("habitat")
        binding.image.setImageResource(arguments?.getInt("image")!!)

    }
}