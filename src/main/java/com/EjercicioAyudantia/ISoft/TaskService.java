package com.EjercicioAyudantia.ISoft;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong nextId = new AtomicLong(1);

    public Task createTask(TaskRequest request) {
        Long id = nextId.getAndIncrement();
        Task task = new Task(id, request.getTitulo(), request.getPrioridad(), request.getFechaLimite(), false);
        tasks.add(task);
        return task;
    }

    public List<Task> findTasks(String prioridad, String titulo, String fechaLimite) {
        List<Task> snapshot;
        synchronized (tasks) {
            snapshot = new ArrayList<>(tasks);
        }

        return snapshot.stream()
                .filter(task -> prioridad == null || prioridad.isEmpty() || prioridad.equalsIgnoreCase(task.getPrioridad()))
                .filter(task -> titulo == null || titulo.isEmpty() || containsIgnoreCase(task.getTitulo(), titulo))
                .filter(task -> fechaLimite == null || fechaLimite.isEmpty() || fechaLimite.equals(task.getFechaLimite()))
                .collect(Collectors.toList());
    }

    public Optional<Task> completeTask(Long id) {
        synchronized (tasks) {
            return tasks.stream()
                    .filter(task -> task.getId().equals(id))
                    .findFirst()
                    .map(task -> {
                        task.setCompletada(true);
                        return task;
                    });
        }
    }

    private boolean containsIgnoreCase(String source, String target) {
        if (source == null || target == null) {
            return false;
        }
        return source.toLowerCase().contains(target.toLowerCase());
    }
}
