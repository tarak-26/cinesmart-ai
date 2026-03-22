package com.cinesmart.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cinesmart.backend.model.Movie;
import com.cinesmart.backend.service.MovieService;

@RestController
@CrossOrigin
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public List<Movie> search(@RequestParam String q) {
        return service.search(q);
    }

    @GetMapping("/recommend/{id}")
    public List<Movie> recommend(@PathVariable int id) {
        return service.recommend(id);
    }

    @GetMapping("/top-rated")
    public List<Movie> topRated() {
        return service.getTopRated();
    }

    @GetMapping("/recent")
    public List<Movie> recent() {
        return service.getRecentMovies();
    }

    @GetMapping("/movies")
    public List<Movie> allMovies() {
        return service.getAllMovies();
    }

    @GetMapping("/genre/{genre}")
    public List<Movie> byGenre(@PathVariable String genre) {
        return service.getByGenre(genre);
    }

    @GetMapping("/language/{language}")
    public List<Movie> byLanguage(@PathVariable String language) {
        return service.getByLanguage(language);
    }
}
