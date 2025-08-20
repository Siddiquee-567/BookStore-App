package ns.javaguides.BookStoreApp.Service;

import ns.javaguides.BookStoreApp.Dto.BookDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookDto create(BookDto dto);

    BookDto getById(Long id);

    Page<BookDto> list(String title, String authorName, Double minPrice, Double maxPrice, Pageable pageable);

    BookDto update(Long id, BookDto dto);

    void delete(Long id);
}
