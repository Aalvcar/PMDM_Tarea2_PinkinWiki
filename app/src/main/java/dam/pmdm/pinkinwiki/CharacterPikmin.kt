package dam.pmdm.pinkinwiki

data class CharacterPikmin (
    val titulo: String,
    val descripcion: String,
    val familia: String,
    val nombre_cientifico: String,
    val habitat: String

){
    fun getImage(): Int{
return when (titulo) {
    "Pikmin rojo" -> R.drawable.redpikmin
    "Pikmin azul" -> R.drawable.bluepikmin
    "Pikmin amarillo" -> R.drawable.yellowpikmin
    "Pikmin blanco" -> R.drawable.whitepikmin
    "Pikmin morado" -> R.drawable.purplepikmin
    "Pikmin pétreo" -> R.drawable.rockpikmin
    "Pikmin alado" -> R.drawable.wingedpikmin
    "Pikmin gélido" -> R.drawable.icepikmin
    "Pikmin luminoso" -> R.drawable.glowpikmin
    else -> R.drawable.redpikmin
}


    }
}