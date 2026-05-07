package com.rikkie.controller;


import com.rikkie.model.TaskItem;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskItemController {

    private final List<TaskItem> tasks = new ArrayList<>();

    public TaskItemController() {

        tasks.add(
                new TaskItem(
                        "T01",
                        "Learn Spring MVC",
                        LocalDate.now().plusDays(5),
                        "HIGH"
                )
        );

        tasks.add(
                new TaskItem(
                        "T02",
                        "Do homework",
                        LocalDate.now().plusDays(3),
                        "MEDIUM"
                )
        );
    }

    @GetMapping("/tasks")
    public String showTasks(Model model) {

        model.addAttribute("tasks", tasks);

        return "task-list";
    }

    @GetMapping("/tasks/add")
    public String showForm(Model model) {

        model.addAttribute("taskItem", new TaskItem());

        return "task-form";
    }

    @PostMapping("/tasks/save")
    public String saveTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "task-form";
        }

        tasks.add(taskItem);

        return "redirect:/tasks";
    }
}