package dz.gravendev.movieapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import dz.gravendev.movieapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val MovieVm = ViewModelProvider(this)[MoviesViewModel::class.java]

        MovieVm.getMovies()

        MovieVm.movies.observe(this){ data ->
            binding.movieListRecycler.adapter = MoviesAdapter(this,data)
            binding.movieListRecycler.layoutManager = GridLayoutManager(this,3)
        }

    }
}