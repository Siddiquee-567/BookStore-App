package ns.javaguides.BookStoreApp.Service;

import ns.javaguides.BookStoreApp.Dto.AuthorDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuthorService {

    AuthorDto create(AuthorDto dto);

    AuthorDto getById(Long id);

    Page<AuthorDto> list(String name, Pageable pageable);

    AuthorDto update(Long id, AuthorDto dto);

    void delete(Long id);
}