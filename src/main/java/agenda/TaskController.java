package agenda;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;



@RestController
public class TaskController {

    private List<Task> tasks = new ArrayList<>(List.of(
            new Task(1L, "Learn Spring Boot", false),
            new Task(2L, "Build REST API", false),
            new Task(3L, "Connect to database", false)
        ));

    // GET all tasks
    @GetMapping("/tasks")
    public List<Task> getTasks() {
        return tasks;
    }

    // GET one task by id
    @GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // POST - create a new task
    @PostMapping("/tasks")
    public Task createTask(@RequestBody Task task) {
        tasks.add(task);
        return task;
    }

    // DELETE - delete task by id
    @DeleteMapping("/tasks/{id}")
    public String deleteTask(@PathVariable Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
        return "Task deleted";
    }


}
