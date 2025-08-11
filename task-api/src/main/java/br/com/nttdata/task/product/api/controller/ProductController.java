package br.com.nttdata.task.product.api.controller;

import br.com.nttdata.task.product.api.model.Product;
import br.com.nttdata.task.product.api.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class ProductController {

    private final TaskService taskService;

    public ProductController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Aqui você pode adicionar métodos para manipular as tarefas, como criar, listar, atualizar e excluir tarefas
    // Por exemplo, um método para listar todas as tarefas:

    @GetMapping("/completed")
    public List<Product> getAllTasksWithFinishStatus() {
        return taskService.getAllCompletedTasks();
    }

    // cria metodo para buscar todas as tarefas
    @GetMapping
    public List<Product> getAllTasks() {
        return taskService.getAllTasks();
    }

     // Exemplo de método para buscar uma tarefa por ID:
     @GetMapping("/{id}")
     public ResponseEntity<Product> getTaskById(@PathVariable Long id) {
         Product product = taskService.getTaskById(id);
         if (product != null) {
             return ResponseEntity.ok(product);
         } else {
             return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
         }
     }

    // Exemplo de método para criar uma nova tarefa:
     @PostMapping
     public ResponseEntity<Product> createTask(@RequestBody Product product) {
         Product createdProduct = taskService.createTask(product);
         return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
     }

    // Exemplo de método para atualizar uma tarefa existente:
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateTask(@PathVariable Long id, @RequestBody Product product) {
        Product updatedProduct = taskService.updateTask(id, product);
        return ResponseEntity.ok(updatedProduct);
    }
}
