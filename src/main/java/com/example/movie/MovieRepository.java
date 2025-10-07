// Write your code here
package com.example.movie;

import com.example.movie.Movie;
import java.util.*;

public interface MovieRepository {
    ArrayList<Movie> movies();

    Movie addMovie(Movie movie);

    Movie movieRequested(int movieId);

    Movie updateMovie(int movieId, Movie movie);

    void deleteMovie(int movieId);
}