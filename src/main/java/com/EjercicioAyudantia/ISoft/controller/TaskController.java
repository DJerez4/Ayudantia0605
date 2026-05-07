package com.EjercicioAyudantia.ISoft.controller;

import com.EjercicioAyudantia.ISoft.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        task.setId(counter.incrementAndGet());
        // El README indica completada: false por defecto al crear
        task.setCompletada(false);
        tasks.add(task);
        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }
}
