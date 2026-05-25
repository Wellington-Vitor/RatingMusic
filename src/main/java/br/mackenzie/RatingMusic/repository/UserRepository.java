package br.mackenzie.RatingMusic.repository;

// Importa a classe de domínio User, que será gerenciada pelo repositório
import br.mackenzie.RatingMusic.model.User;

// Importa a interface JpaRepository, que fornece métodos prontos para operações no banco
import org.springframework.data.jpa.repository.JpaRepository;

// Indica que esta interface é um componente Spring responsável por acessar o banco de dados
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

// Marca esta interface como um repositório da aplicação, permitindo sua injeção automática
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    // Define um metodo de consulta personalizado para buscar um usuário pelo e-mail
    // O Spring Data JPA implementa automaticamente essa lógica com base no nome do metodo
    Optional<User> findByEmail(String email);
}