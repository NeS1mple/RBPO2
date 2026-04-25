package ru.mtuci.lab1.controller;

import org.springframework.web.bind.annotation.*;
import ru.mtuci.lab1.model.CinemaSession;

import java.util.*;

@RestController
@RequestMapping("/sessions")
public class CinemaSessionController {
    private final Map<Long, CinemaSession> sessions = new HashMap<>();
    private Long nextId = 1L;

    @PostMapping
    public CinemaSession create(@RequestBody CinemaSession session) {
        session.setId(nextId++);
        sessions.put(session.getId(), session);
        return session;
    }

    @GetMapping
    public List<CinemaSession> getAll() {
        return new ArrayList<>(sessions.values());
    }

    @GetMapping("/{id}")
    public CinemaSession getById(@PathVariable Long id) {
        return sessions.get(id);
    }

    @PutMapping("/{id}")
    public CinemaSession update(@PathVariable Long id, @RequestBody CinemaSession session) {
        session.setId(id);
        sessions.put(id, session);
        return session;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        sessions.remove(id);
    }
}