package br.com.nttdata.task.product.api.service;

import br.com.nttdata.task.product.api.model.Product;
import br.com.nttdata.task.product.api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final ProductRepository productRepository;

    public TaskServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Cria um método que retorna todas as tarefas com status FINALIZADA
    @Override
    public List<Product> getAllCompletedTasks() {
        // Aqui você implementaria a lógica para buscar as tarefas finalizadas
        // Por enquanto, vamos retornar uma string de exemplo
        return productRepository.findByStatus("FINALIZADA");
    }

    @Override
    public List<Product> getAllTasks() {
        return productRepository.findAll();
    }

    // cria metodo para registrar uma nova tarefa
    @Override
    public Product createTask(Product product) {
        // Aqui você implementaria a lógica para salvar uma nova tarefa
        return productRepository.save(product);
    }

    //cria metodo para atualizar uma tarefa existente
    @Override
    public Product updateTask(Long id, Product product) {
        // Aqui você implementaria a lógica para atualizar uma tarefa existente
        // Primeiro, você deve verificar se a tarefa existe
        return productRepository.findById(id)
                .map(existingTask -> {
                    existingTask.setTitle(product.getTitle());
                    existingTask.setDescription(product.getDescription());
                    return productRepository.save(existingTask);
                })
                .orElseThrow(() -> new RuntimeException("Task not found with id " + id));
    }

    // cria metodo para excluir uma tarefa
    @Override
    public void deleteTask(Long id) {
        // Aqui você implementaria a lógica para excluir uma tarefa
        productRepository.deleteById(id);
    }

    @Override
    public Product getTaskById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id " + id));
    }
}
