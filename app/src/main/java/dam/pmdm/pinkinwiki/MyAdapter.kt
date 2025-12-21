package dam.pmdm.pinkinwiki

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.pinkinwiki.databinding.CharacterItemBinding

/**
 * Adaptador para RecyclerView que muestra una lista de personajes Pikmin.
 *
 * @property characterList Lista de objetos CharacterPikmin a mostrar
 * @property onItemClick Lambda que se ejecuta cuando se selecciona un elemento de la lista
 */
class MyAdapter(
    private val characterList: List<CharacterPikmin>,
    private val onItemClick: (CharacterPikmin) -> Unit
) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    /**
     * Infla la vista de cada item de la lista y crea un ViewHolder.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = CharacterItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyViewHolder(binding)
    }

    /**
     * Asocia un objeto CharacterPikmin a un ViewHolder para mostrar sus datos.
     *
     * @param holder ViewHolder a actualizar
     * @param position Posición del item en la lista
     */
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(characterList[position])
    }

    /**
     * Devuelve el número de elementos en la lista.
     */
    override fun getItemCount(): Int {
        return characterList.size
    }

    /**
     * ViewHolder para un item de la lista de personajes.
     *
     * @property binding Binding del layout del item
     */
    inner class MyViewHolder(val binding: CharacterItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        /**
         * Vincula los datos del personaje a los elementos de la UI.
         *
         * @param character Personaje a mostrar
         */
        fun bind(character: CharacterPikmin) {
            binding.characterName.text = character.titulo
            binding.characterImage.setImageResource(character.getImage())

            // Configura el click listener para el item
            binding.root.setOnClickListener {
                onItemClick(character)
            }
        }
    }
}
