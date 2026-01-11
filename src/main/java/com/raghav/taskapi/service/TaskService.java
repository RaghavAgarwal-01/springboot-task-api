package com.raghav.taskapi.service;

import com.raghav.taskapi.model.Task;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
@Service
public class TaskService {

    private List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task addTask(Task task) {
        task.setId(nextId);
        nextId++;
        tasks.add(task);
        return task;
    }
}
