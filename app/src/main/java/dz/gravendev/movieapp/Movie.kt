package dz.gravendev.movieapp

data class Movie(
    val id: String,
    val description: String,
    val year: Int,
    val genre: ArrayList<String>,
    val big_image: String,
    val image: String,
    val title: String,
    val rank: Int,
    val trailer_embed_link: String,
    val trailer: String,
    val rating: String
    )
