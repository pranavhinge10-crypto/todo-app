package com.app.todoapp.controller;

import com.app.todoapp.models.Task;
import com.app.todoapp.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
//@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String getTasks(Model model) //model interface
    {

        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks"; //thymleaf mapping for frontend
    }


    @PostMapping
    public String createTask(@RequestParam String title) //model interface
    {

         taskService.createTask(title);

        return "redirect:/"; //thymleaf mapping for frontend
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) //model interface
    {

        taskService.deleteTask(id);
        return "redirect:/";  //thymleaf mapping for frontend
    }


    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id) //model interface
    {

        taskService.toggleTask(id);
        return "redirect:/";  //thymleaf mapping for frontend
    }
}
