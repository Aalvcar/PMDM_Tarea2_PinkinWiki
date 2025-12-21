package dam.pmdm.pinkinwiki

/**
 * Data class que representa un Pikmin con sus propiedades principales.
 *
 * @property titulo Nombre del Pikmin.
 * @property descripcion Descripción del Pikmin.
 * @property familia Familia a la que pertenece el Pikmin.
 * @property nombre_cientifico Nombre científico del Pikmin.
 * @property habitat Habitats en los que se encuentra el Pikmin.
 */
data class CharacterPikmin(
    val titulo: String,
    val descripcion: String,
    val familia: String,
    val nombre_cientifico: String,
    val habitat: String
) {

    /**
     * Devuelve el recurso drawable asociado a este Pikmin según su nombre científico.
     *
     * @return El id del recurso drawable correspondiente al Pikmin.
     *         Si el nombre científico no coincide con ninguno definido, devuelve el Pikmin rojo por defecto.
     */
    fun getImage(): Int {
        return when (nombre_cientifico) {
            "Pikminidae rubrus" -> R.drawable.redpikmin
            "Pikminidae caerula" -> R.drawable.bluepikmin
            "Pikminidae auribus" -> R.drawable.yellowpikmin
            "Pikminidae venalbius" -> R.drawable.whitepikmin
            "Pikminidae yokozunum" -> R.drawable.purplepikmin
            "Pikminidae habisaxum" -> R.drawable.rockpikmin
            "Pikminidae volarosa" -> R.drawable.wingedpikmin
            "Pikminidae habiglacius" -> R.drawable.icepikmin
            "Pikminidae supravelum" -> R.drawable.glowpikmin
            else -> R.drawable.redpikmin
        }
    }
}
