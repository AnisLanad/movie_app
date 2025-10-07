package dz.gravendev.movieapp

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path
import java.util.ArrayList

interface MoviesApi {
@Headers(
    "x-rapidapi-key: d2ac3c2d59msh6b0be7db9c5f062p105ff5jsn0427bee51c13",
    "x-rapidapi-host: imdb-top-100-movies.p.rapidapi.com",
    "Content-type: application/json"
)
@GET(".")
suspend fun getTopMovies():Response<ArrayList<Movie>>

@Headers(
    "x-rapidapi-key: d2ac3c2d59msh6b0be7db9c5f062p105ff5jsn0427bee51c13",
    "x-rapidapi-host: imdb-top-100-movies.p.rapidapi.com",
    "Content-type: application/json")

@GET("/{movie_id}")
suspend fun getMovieDetails(
    @Path("movie_id") MovieId: String
): Response<Movie>







}