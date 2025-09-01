package com.learnings.Movies;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "Movies")
//This annotation takes care of getters, setters, toString, hashCode and equals methods
@Data
//Takes care of generating constructor with all the properties
@AllArgsConstructor
//Takes care of generating no args constructor
@NoArgsConstructor
public class Movie{

    @Id
    //This property helps the framework to identify the document uniquely in the collection
    private ObjectId id;
    private String imdbId;
    private String title;
    private String releaseDate;
    private String rating;
    private String poster;
    private String trailerLink;
    private List<String> genres;
    private List<String> backdrops;

    private List<String> reviewIds;


}