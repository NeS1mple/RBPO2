package ru.mtuci.lab1.controller;

import org.springframework.web.bind.annotation.*;
import ru.mtuci.lab1.model.Hall;

import java.util.*;

@RestController
@RequestMapping("/halls")
public class HallController {
    private final Map<Long, Hall> halls = new HashMap<>();
    private Long nextId = 1L;

    @PostMapping
    public Hall create(@RequestBody Hall hall) {
        hall.setId(nextId++);
        halls.put(hall.getId(), hall);
        return hall;
    }

    @GetMapping
    public List<Hall> getAll() {
        return new ArrayList<>(halls.values());
    }

    @GetMapping("/{id}")
    public Hall getById(@PathVariable Long id) {
        return halls.get(id);
    }

    @PutMapping("/{id}")
    public Hall update(@PathVariable Long id, @RequestBody Hall hall) {
        hall.setId(id);
        halls.put(id, hall);
        return hall;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        halls.remove(id);
    }
}