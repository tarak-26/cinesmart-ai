package com.cinesmart.backend.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cinesmart.backend.model.Movie;

/**
 * AI/ML Service - Content-Based Movie Recommendation Engine
 * Uses Cosine Similarity style weighted scoring
 */
@Service
public class AIMovieRecommendationService {

    /**
     * AI-Powered Movie Recommendation
     * 3-parameter version (Controller compatible)
     */
    public List<Movie> getAIRecommendations(
            Movie selectedMovie,
            List<Movie> allMovies,
            int limit) {

        if (selectedMovie == null || allMovies == null || allMovies.isEmpty()) {
            return Collections.emptyList();
        }

        Map<Movie, Double> similarityScores = new HashMap<>();

        for (Movie movie : allMovies) {

            if (movie.getId() == selectedMovie.getId()) {
                continue;
            }

            double score = calculateSimilarityScore(selectedMovie, movie);
            similarityScores.put(movie, score);
        }

        return similarityScores.entrySet().stream()
                .sorted(Map.Entry.<Movie, Double>comparingByValue().reversed())
                .limit(limit)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Weighted similarity scoring
     */
    private double calculateSimilarityScore(Movie movie1, Movie movie2) {

        double genreSim = calculateGenreSimilarity(movie1.getGenre(), movie2.getGenre());
        double langSim = calculateLanguageSimilarity(movie1.getLanguage(), movie2.getLanguage());
        double directorSim = calculateDirectorSimilarity(movie1.getDirector(), movie2.getDirector());
        double yearSim = calculateYearSimilarity(movie1.getYear(), movie2.getYear());

        return (genreSim * 0.50)
                + (langSim * 0.25)
                + (directorSim * 0.15)
                + (yearSim * 0.10);
    }

    /**
     * Genre similarity (Jaccard)
     */
    private double calculateGenreSimilarity(String genre1, String genre2) {
        if (genre1 == null || genre2 == null) return 0.0;

        Set<String> g1 = new HashSet<>(Arrays.asList(genre1.toLowerCase().split(",")));
        Set<String> g2 = new HashSet<>(Arrays.asList(genre2.toLowerCase().split(",")));

        Set<String> intersection = new HashSet<>(g1);
        intersection.retainAll(g2);

        Set<String> union = new HashSet<>(g1);
        union.addAll(g2);

        if (union.isEmpty()) return 0.0;
        return (double) intersection.size() / union.size();
    }

    /**
     * Language similarity
     */
    private double calculateLanguageSimilarity(String l1, String l2) {
        if (l1 == null || l2 == null) return 0.0;
        return l1.equalsIgnoreCase(l2) ? 1.0 : 0.0;
    }

    /**
     * Director similarity
     */
    private double calculateDirectorSimilarity(String d1, String d2) {
        if (d1 == null || d2 == null) return 0.0;
        return d1.equalsIgnoreCase(d2) ? 1.0 : 0.3;
    }

    /**
     * Year similarity
     */
    private double calculateYearSimilarity(int y1, int y2) {
        int diff = Math.abs(y1 - y2);

        if (diff <= 2) return 1.0;
        if (diff <= 5) return 0.7;
        if (diff <= 10) return 0.4;
        if (diff <= 20) return 0.2;
        return 0.0;
    }

    /**
     * Movie statistics (Cloud analytics ready)
     */
    public Map<String, Object> getMovieStatistics(List<Movie> movies) {

        Map<String, Object> stats = new HashMap<>();

        stats.put("totalMovies", movies.size());

        Map<String, Long> byLanguage = movies.stream()
                .collect(Collectors.groupingBy(Movie::getLanguage, Collectors.counting()));

        stats.put("byLanguage", byLanguage);

        double avgRating = movies.stream()
                .mapToDouble(Movie::getRating)
                .average()
                .orElse(0.0);

        stats.put("averageRating", Math.round(avgRating * 10) / 10.0);

        return stats;
    }

    /**
     * Popular genres
     */
    public Map<String, Integer> getPopularGenres(List<Movie> movies) {

        Map<String, Integer> genreCount = new HashMap<>();

        for (Movie movie : movies) {
            if (movie.getGenre() != null) {
                for (String genre : movie.getGenre().split(",")) {
                    genre = genre.trim();
                    genreCount.put(genre,
                            genreCount.getOrDefault(genre, 0) + 1);
                }
            }
        }

        return genreCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}