package com.EjercicioAyudantia.ISoft;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final List<Task> tasks = Collections.synchronizedList(new ArrayList<>());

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

    private boolean containsIgnoreCase(String source, String target) {
        if (source == null || target == null) {
            return false;
        }
        return source.toLowerCase().contains(target.toLowerCase());
    }

    public Task completeTask(Long id) {
        synchronized (tasks) {
            for (Task task : tasks) {
                if (task.getId().equals(id)) {
                    task.setCompletada(true);
                    return task;
                }
            }
        }
        return null;
    }
}
