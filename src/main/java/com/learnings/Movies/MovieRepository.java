package com.learnings.Movies;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
//MongoRepository is a generic interface that takes two parameters, the first is the type of the document and the second is the type of the id
import org.springframework.stereotype.Repository;


//Data access layer - talks to database
@Repository
public interface MovieRepository extends MongoRepository<Movie, ObjectId> {
    //the method name should be same as the field name in the document
    //The framework can understand that you are querying based on IMDB id, it can automatically generate the query for you
    //SUPER SMART! BAM!
    Optional<Movie> findByImdbId(String imdbId);
}
