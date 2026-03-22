package com.cinesmart.backend.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cinesmart.backend.model.Movie;

/**
 * AI/ML Service - Hybrid Movie Recommendation Engine
 * 
 * Combines:
 * 1. Metadata-based similarity (Genre, Language, Director, Year)
 * 2. Optional Story-based similarity (for Indian dataset)
 */
@Service
public class AIMovieRecommendationService {

    // ============================================================
    // MAIN HYBRID RECOMMENDATION METHOD
    // ============================================================

    public List<Movie> getAIRecommendations(
            Movie selectedMovie,
            List<Movie> allMovies,
            Map<String, String> movieStories, // title -> story text
            int limit) {

        if (selectedMovie == null || allMovies == null || allMovies.isEmpty()) {
            return Collections.emptyList();
        }

        Map<Movie, Double> finalScores = new HashMap<>();

        for (Movie movie : allMovies) {

            if (movie.getId() == selectedMovie.getId()) {
                continue;
            }

            double metadataScore = calculateMetadataSimilarity(selectedMovie, movie);
            double storyScore = calculateStorySimilarity(selectedMovie, movie, movieStories);

            // Final Hybrid Score
            double finalScore = (metadataScore * 0.7) + (storyScore * 0.3);

            finalScores.put(movie, finalScore);
        }

        return finalScores.entrySet().stream()
                .sorted(Map.Entry.<Movie, Double>comparingByValue().reversed())
                .limit(limit)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // ============================================================
    // METADATA SIMILARITY
    // ============================================================

    private double calculateMetadataSimilarity(Movie movie1, Movie movie2) {

        double genreSim = calculateGenreSimilarity(movie1.getGenre(), movie2.getGenre());
        double langSim = calculateLanguageSimilarity(movie1.getLanguage(), movie2.getLanguage());
        double directorSim = calculateDirectorSimilarity(movie1.getDirector(), movie2.getDirector());
        double yearSim = calculateYearSimilarity(movie1.getYear(), movie2.getYear());

        return (genreSim * 0.50)
                + (langSim * 0.25)
                + (directorSim * 0.15)
                + (yearSim * 0.10);
    }

    private double calculateGenreSimilarity(String genre1, String genre2) {
        if (genre1 == null || genre2 == null) return 0.0;

        Set<String> set1 = new HashSet<>(Arrays.asList(genre1.toLowerCase().split(",")));
        Set<String> set2 = new HashSet<>(Arrays.asList(genre2.toLowerCase().split(",")));

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        if (union.isEmpty()) return 0.0;

        return (double) intersection.size() / union.size();
    }

    private double calculateLanguageSimilarity(String lang1, String lang2) {
        if (lang1 == null || lang2 == null) return 0.0;
        return lang1.equalsIgnoreCase(lang2) ? 1.0 : 0.0;
    }

    private double calculateDirectorSimilarity(String d1, String d2) {
        if (d1 == null || d2 == null) return 0.0;
        return d1.equalsIgnoreCase(d2) ? 1.0 : 0.3;
    }

    private double calculateYearSimilarity(int y1, int y2) {
        int diff = Math.abs(y1 - y2);
        if (diff <= 2) return 1.0;
        if (diff <= 5) return 0.7;
        if (diff <= 10) return 0.4;
        if (diff <= 20) return 0.2;
        return 0.0;
    }

    // ============================================================
    // STORY SIMILARITY (Indian Dataset)
    // ============================================================

    private double calculateStorySimilarity(
            Movie movie1,
            Movie movie2,
            Map<String, String> movieStories) {

        if (movieStories == null) return 0.0;

        String story1 = movieStories.getOrDefault(movie1.getTitle(), "");
        String story2 = movieStories.getOrDefault(movie2.getTitle(), "");

        if (story1.isEmpty() || story2.isEmpty()) return 0.0;

        return cosineSimilarity(story1.toLowerCase(), story2.toLowerCase());
    }

    private double cosineSimilarity(String text1, String text2) {

        Map<String, Integer> freq1 = wordFrequency(text1);
        Map<String, Integer> freq2 = wordFrequency(text2);

        Set<String> allWords = new HashSet<>();
        allWords.addAll(freq1.keySet());
        allWords.addAll(freq2.keySet());

        double dotProduct = 0.0;
        double magnitude1 = 0.0;
        double magnitude2 = 0.0;

        for (String word : allWords) {
            int f1 = freq1.getOrDefault(word, 0);
            int f2 = freq2.getOrDefault(word, 0);

            dotProduct += f1 * f2;
            magnitude1 += f1 * f1;
            magnitude2 += f2 * f2;
        }

        if (magnitude1 == 0 || magnitude2 == 0) return 0.0;

        return dotProduct / (Math.sqrt(magnitude1) * Math.sqrt(magnitude2));
    }

    private Map<String, Integer> wordFrequency(String text) {

        Map<String, Integer> freq = new HashMap<>();

        for (String word : text.split("\\W+")) {

            if (word.length() < 4) continue; // remove small noise words

            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        return freq;
    }

    // ============================================================
    // STATISTICS (UNCHANGED)
    // ============================================================

    public Map<String, Object> getMovieStatistics(List<Movie> movies) {

        Map<String, Object> stats = new HashMap<>();

        stats.put("totalMovies", movies.size());

        Map<String, Long> languageCount = movies.stream()
                .collect(Collectors.groupingBy(Movie::getLanguage, Collectors.counting()));

        stats.put("byLanguage", languageCount);

        double avgRating = movies.stream()
                .mapToDouble(Movie::getRating)
                .average()
                .orElse(0.0);

        stats.put("averageRating", Math.round(avgRating * 10) / 10.0);

        return stats;
    }
}