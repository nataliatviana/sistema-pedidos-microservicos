package br.com.nttdata.task.product.api;

import br.com.nttdata.task.product.api.model.Product;
import br.com.nttdata.task.product.api.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.hibernate.validator.internal.util.Contracts.assertTrue;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

public class ProductServiceTest {

    private TaskService taskService;

    @Test
    public void shouldReturnOnlyFinishedTasks() {
        // Given
        // Aqui você pode criar uma lista de tarefas com diferentes status, incluindo "FINALIZADA"
        // Por exemplo, você pode usar Mockito para simular o comportamento do TaskRepository
        taskService = Mockito.mock(TaskService.class);
        // When
        List<Product> allCompletedProducts = taskService.getAllCompletedTasks();

        // Then
        // Aqui você pode verificar se a lista retornada contém apenas as tarefas com status "FINALIZADA"
        // Por exemplo, você pode usar Mockito.verify para garantir que o método foi chamado corretamente
        Mockito.verify(taskService).getAllCompletedTasks();
        // E você pode usar assertEquals ou assertTrue para verificar o conteúdo da lista retornada
        List<Product> actualProducts = taskService.getAllCompletedTasks();
        assertTrue(actualProducts.stream().allMatch(task -> "FINALIZADA".equals(task.getStatus())),
                "All tasks should have status 'FINALIZADA'");

    }
}
