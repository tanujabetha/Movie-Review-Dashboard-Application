package com.learnings.Movies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private MongoTemplate mongoTemplate;
    //Mongo template is another way to interact with the database
    //It provides a lot of methods to interact with the database
    //We can use it to perform complex queries that are not possible with the repository interface
    //We can also use it to perform bulk operations
    //We can also use it to perform transactions
    public Review addReview(String reviewBody, String imdbid)
    {//finds based on imdbid and adds review
        Review review = reviewRepo.insert(new Review(reviewBody));
            // Fetch the movie by imdbId
            Movie movie = mongoTemplate.findOne(
                org.springframework.data.mongodb.core.query.Query.query(Criteria.where("imdbId").is(imdbid)),
                Movie.class
            );
            if (movie != null) {
                if (movie.getReviewIds() == null) {
                    movie.setReviewIds(new java.util.ArrayList<>());
                }
                    movie.getReviewIds().add(review.getReviewBody());
                mongoTemplate.save(movie);
            }
            return review;
    }
}
