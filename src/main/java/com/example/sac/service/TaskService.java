package com.example.sac.service;

import com.example.sac.model.Task;
import java.util.List;

public interface TaskService {
    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task createTask(Task task);

    Task updateTask(Long id, Task taskDetails);

    void deleteTask(Long id);
}
