package com.example.demo.controller;

// ✅ Spring imports
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import com.example.demo.model.Todo;

// ✅ Java imports
import java.util.List;

// ✅ Your model import

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    // 🔥 In-memory list (acts like DB)
    private List<Todo> todos = new ArrayList<>(List.of(
        new Todo(1L, "Learn Spring Boot", false),
        new Todo(2L, "Build API", true)
    ));

    // ✅ GET ALL
    @GetMapping
    public List<Todo> getTodos() {
        return todos;
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public Todo getTodoById(@PathVariable Long id) {
        return todos.stream()
                .filter(todo -> todo.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    // ✅ CREATE (ADD)
    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        // simple ID generation
        long newId = todos.size() + 1;
        todo.setId(newId);
        todos.add(todo);
        return todo;
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo updatedTodo) {
        for (Todo todo : todos) {
            if (todo.getId().equals(id)) {
                todo.setTitle(updatedTodo.getTitle());
                todo.setCompleted(updatedTodo.isCompleted());
                return todo;
            }
        }
        throw new RuntimeException("Todo not found");
    }

    //   ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Long id) {
        boolean removed = todos.removeIf(todo -> todo.getId().equals(id));
        if (!removed) {
            throw new RuntimeException("Todo not found");
        }
        return "Deleted successfully";
    }



}