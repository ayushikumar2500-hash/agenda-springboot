package agenda;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskControllerTest {

    @LocalServerPort
    private int port;

    private RestTemplate restTemplate = new RestTemplate();

    private String base() {
        return "http://localhost:" + port;
    }

    @Test
    void shouldReturnAllTasks() {
        ResponseEntity<String> response = restTemplate.getForEntity(base() + "/tasks", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void shouldCreateTask() {
        Task task = new Task(null, "Test task", false);
        ResponseEntity<Task> response = restTemplate.postForEntity(base() + "/tasks", task, Task.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Test task", response.getBody().getTitle());
        assertFalse(response.getBody().isCompleted());
    }

    @Test
    void shouldDeleteTask() {
        Task task = new Task(null, "Task to delete", false);
        ResponseEntity<Task> created = restTemplate.postForEntity(base() + "/tasks", task, Task.class);
        Long id = created.getBody().getId();
        restTemplate.delete(base() + "/tasks/" + id);
        ResponseEntity<String> response = restTemplate.getForEntity(base() + "/tasks/" + id, String.class);
        assertTrue(response.getBody() == null || response.getBody().contains("null"));
    }
}