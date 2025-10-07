package dz.gravendev.movieapp

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MovieViewHolder(itemView: View):RecyclerView.ViewHolder(itemView) {
    val MovieTitle: TextView = itemView.findViewById(R.id.movie_title)
    val MovieImage: ImageView = itemView.findViewById(R.id.movie_image)
    val MovieGenre: TextView = itemView.findViewById(R.id.movie_genre)
    val MovieRating: TextView = itemView.findViewById(R.id.movie_rating)
    val MovieYear: TextView = itemView.findViewById(R.id.movie_year)
}