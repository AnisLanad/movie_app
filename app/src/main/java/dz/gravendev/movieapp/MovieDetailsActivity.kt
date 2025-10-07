package dz.gravendev.movieapp

import android.os.Bundle
import android.webkit.WebChromeClient
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.size
import androidx.lifecycle.ViewModelProvider
import dz.gravendev.movieapp.databinding.ActivityMovieDetailsBinding

class MovieDetailsActivity : AppCompatActivity() {
    lateinit var binding: ActivityMovieDetailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMovieDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val movieId = intent.extras!!.getString("movieId")


        val movieVm = ViewModelProvider(this)[MoviesViewModel::class.java]
        movieVm.getMovieDetails(movieId!!)



        movieVm.movieDetails.observe(this){movie ->
            binding.movieDetailsTitle.text = movie.title
            binding.movieDetailsDescription.text = movie.description
            binding.movieDetailsRating.text = movie.rating


            binding.webView.settings.javaScriptEnabled = true
            binding.webView.loadUrl(movie.trailer_embed_link)
            binding.webView.webChromeClient = WebChromeClient()
        }




    }
}