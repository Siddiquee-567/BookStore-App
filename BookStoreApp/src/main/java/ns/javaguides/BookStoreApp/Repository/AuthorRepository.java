package ns.javaguides.BookStoreApp.Repository;

import ns.javaguides.BookStoreApp.Entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    List<Author> findByAuthorNameContainingIgnoreCase(String authorName);
}
