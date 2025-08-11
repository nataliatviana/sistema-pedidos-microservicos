package br.com.nttdata.task.product.api.repository;

import br.com.nttdata.task.product.api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Aqui você pode adicionar métodos personalizados de consulta, se necessário
    // Por exemplo, para buscar tarefas por status ou por usuário

    // Exemplo de método personalizado:
    List<Product> findByStatus(String status);
}
