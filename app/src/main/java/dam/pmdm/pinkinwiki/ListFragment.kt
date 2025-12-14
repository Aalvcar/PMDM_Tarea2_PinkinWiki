package dam.pmdm.pinkinwiki

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.google.gson.reflect.TypeToken
import com.google.gson.Gson
import dam.pmdm.pinkinwiki.databinding.FragmentListBinding

class ListFragment : Fragment() {

    private lateinit var binding: FragmentListBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.pikminRecyclerview.layoutManager = GridLayoutManager(requireContext(), 3)
        binding.pikminRecyclerview.adapter = MyAdapter(loadPikminJson()) { selectedCharacter ->
            Toast.makeText(
                requireContext(),
                "Se ha seleccionado el Pikmin: ${selectedCharacter.titulo}",
                Toast.LENGTH_SHORT
            ).show()

           val bundle = Bundle()
            bundle.putString("titulo",selectedCharacter.titulo)
            bundle.putString("descripcion",selectedCharacter.descripcion)
            bundle.putString("habitat",selectedCharacter.habitat)
            bundle.putInt("image",selectedCharacter.getImage())
            findNavController().navigate(R.id.detailsFragment,bundle)
        }
    }

    private fun loadPikminJson(): List<CharacterPikmin> {
        val inputStream = resources.openRawResource(R.raw.pikmin)
        val jsonString = inputStream.bufferedReader().use { it.readText() }

        val listType = object : TypeToken<List<CharacterPikmin>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }

}