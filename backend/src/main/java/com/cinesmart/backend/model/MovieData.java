package com.cinesmart.backend.model;

import java.util.HashMap;
import java.util.Map;

public class MovieData {

    public static Map<Integer, Map<Integer, Integer>> userMovieRatings = new HashMap<>();

    static {
        addRating(1, 101, 5);
        addRating(1, 102, 4);

        addRating(2, 101, 5);
        addRating(2, 103, 4);

        addRating(3, 102, 5);
        addRating(3, 104, 4);

        addRating(4, 101, 4);
        addRating(4, 105, 5);
    }

    private static void addRating(int user, int movie, int rating) {
        userMovieRatings
                .computeIfAbsent(user, k -> new HashMap<>())
                .put(movie, rating);
    }
}
