package ss10.javaweb.it210_ss10.controller;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ss10.javaweb.it210_ss10.model.dto.TaskItem;

import java.time.LocalDate;
import java.util.*;

@Controller
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        TaskItem t1 = new TaskItem();
        t1.setId("CV01");
        t1.setTitle("Học Java Spring");
        t1.setDeadline(LocalDate.now().plusDays(5));
        t1.setPriority("HIGH");

        TaskItem t2 = new TaskItem();
        t2.setId("CV02");
        t2.setTitle("Làm bài tập MVC");
        t2.setDeadline(LocalDate.now().plusDays(3));
        t2.setPriority("MEDIUM");

        tasks.add(t1);
        tasks.add(t2);
    }

    @GetMapping("/tasks")
    public String getTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks")
    public String saveTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "task-form";
        }
        tasks.add(taskItem);
        taskItem.setId(UUID.randomUUID().toString());

        return "redirect:/tasks";
    }
}