package br.com.nttdata.task.product.api.service;

import br.com.nttdata.task.product.api.model.Product;

import java.util.List;

public interface TaskService {
    // Cria um método que retorna todas as tarefas com status FINALIZADA
    List<Product> getAllCompletedTasks();

    // Cria um método que retorna todas as tarefas com qualquer status
    List<Product> getAllTasks();

    // cria metodo para registrar uma nova tarefa
    Product createTask(Product product);

    //cria metodo para atualizar uma tarefa existente
    Product updateTask(Long id, Product product);

    // cria metodo para excluir uma tarefa
    void deleteTask(Long id);

    Product getTaskById(Long id);
}
