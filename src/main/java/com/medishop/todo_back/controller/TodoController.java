package com.medishop.todoback;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoRepository repo;
    public TodoController(TodoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Todo> getAll() { return repo.findAll(); }

    @PostMapping
    public Todo create(@RequestBody Todo todo) { return repo.save(todo); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}