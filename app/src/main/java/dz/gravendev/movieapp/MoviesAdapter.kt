package dz.gravendev.movieapp

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

class MoviesAdapter(
    val context: Context,
    val data: ArrayList<Movie>
): RecyclerView.Adapter<MovieViewHolder>()  {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        return MovieViewHolder(
            LayoutInflater.from(context).inflate(R.layout.movie_item,parent,false)

        )
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        Picasso.get().load(data[position].image).into(holder.MovieImage)
        holder.MovieTitle.text = data[position].title
        holder.MovieYear.text = data[position].year.toString()
        holder.MovieGenre.text = data[position].genre[0]
        holder.MovieRating.text = data[position].rating

        holder.itemView.setOnClickListener {
            val intent = Intent(context,MovieDetailsActivity::class.java)
            intent.putExtra("movieId",data[position].id)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return data.size
    }
}