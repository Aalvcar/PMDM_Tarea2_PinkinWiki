package dam.pmdm.pinkinwiki

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.pinkinwiki.databinding.CharacterItemBinding

class MyAdapter(
    private val characterList: List<CharacterPikmin>,
    private val onItemClick: (CharacterPikmin) -> Unit
) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = CharacterItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(characterList[position])
    }

    override fun getItemCount(): Int {
        return characterList.size
    }

    inner class MyViewHolder(val binding: CharacterItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(character: CharacterPikmin) {
            binding.characterName.text = character.titulo
            binding.characterImage.setImageResource(character.getImage())

            binding.root.setOnClickListener {
                onItemClick(character)
            }
        }
    }}
