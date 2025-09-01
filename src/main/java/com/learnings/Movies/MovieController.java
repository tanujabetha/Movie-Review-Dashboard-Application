package com.learnings.Movies;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("api/v1/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @GetMapping
    //Respnse entity is a genric class that contains the response body, headers and status code
    //The flow is that we call the service method from the controller and the service method calls the repository method to fetch data from the database
    //The service method then returns the data to the controller method which then returns the data to the client
    public ResponseEntity<List<Movie>> getAllMovies(){
        return new ResponseEntity<List<Movie>>(movieService.allMovies(), HttpStatus.OK);
    }
    //Single movie by id
    @GetMapping("/{imdbid}")
    //Using path variable to let the framework know that the id in the url is a variable
    public ResponseEntity<Optional<Movie>> getSingleMovie(@PathVariable String imdbid)
    {
        return new ResponseEntity<Optional<Movie>>(movieService.singleMovie(imdbid), HttpStatus.OK);
    }
}
