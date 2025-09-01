package com.learnings.Movies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.HttpStatus;
import java.util.Map;
@RestController
//POST Methods
@RequestMapping("/api/v1/reviews")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;

    @PostMapping
    public ResponseEntity<Review> reviewMovie(@RequestBody Map<String, String> payload)
    {
        String imdbId = payload.get("imdbId");
        String reviewBody = payload.get("reviewBody");
        return new ResponseEntity<Review>(reviewService.addReview(reviewBody, imdbId), HttpStatus.OK);
    }
    
    
}
