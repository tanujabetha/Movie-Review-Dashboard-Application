package com.learnings.Movies;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
//We will write database access methods here
public class MovieService {
    @Autowired
    //We want the framework to instantiate the repository class and inject it here
//We need reference to the repository here to fetch data from the database
    private MovieRepository movieRepo;

    public List<Movie> allMovies(){
        return movieRepo.findAll();
    }
    
    public Optional<Movie> singleMovie(String imdbId)
    {
        return movieRepo.findByImdbId(imdbId);
    }
}
