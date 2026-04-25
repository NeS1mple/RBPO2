package ru.mtuci.lab1.controller;

import org.springframework.web.bind.annotation.*;
import ru.mtuci.lab1.model.Movie;

import java.util.*;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final Map<Long, Movie> movies = new HashMap<>();
    private Long nextId = 1L;

    @PostMapping
    public Movie create(@RequestBody Movie movie) {
        movie.setId(nextId++);
        movies.put(movie.getId(), movie);
        return movie;
    }

    @GetMapping
    public List<Movie> getAll() {
        return new ArrayList<>(movies.values());
    }

    @GetMapping("/{id}")
    public Movie getById(@PathVariable Long id) {
        return movies.get(id);
    }

    @PutMapping("/{id}")
    public Movie update(@PathVariable Long id, @RequestBody Movie movie) {
        movie.setId(id);
        movies.put(id, movie);
        return movie;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        movies.remove(id);
    }
}