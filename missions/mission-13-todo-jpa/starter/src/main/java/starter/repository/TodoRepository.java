package starter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import starter.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
