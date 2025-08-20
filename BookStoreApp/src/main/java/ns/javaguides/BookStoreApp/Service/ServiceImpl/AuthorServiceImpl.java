package ns.javaguides.BookStoreApp.Service.ServiceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ns.javaguides.BookStoreApp.Dto.AuthorDto;
import ns.javaguides.BookStoreApp.Entity.Author;
import ns.javaguides.BookStoreApp.Mapper.AuthorMapper;
import ns.javaguides.BookStoreApp.Repository.AuthorRepository;
import ns.javaguides.BookStoreApp.Service.AuthorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    public AuthorDto create(AuthorDto dto) {
        Author a = AuthorMapper.toEntity(dto);
        a = authorRepository.save(a);
        return AuthorMapper.toDto(a);
    }

    @Override
    @Transactional
    public AuthorDto getById(Long id) {
        return authorRepository.findById(id)
                .map(AuthorMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + id));
    }

    @Override
    @Transactional
    public Page<AuthorDto> list(String name, Pageable pageable) {
        if (name != null && !name.isBlank()) {
            // fetch matching authors (non-paged)
            List<AuthorDto> dtos = authorRepository.findByAuthorNameContainingIgnoreCase(name)
                    .stream()
                    .map(AuthorMapper::toDto)
                    .toList();

            // manually wrap into a PageImpl
            return new PageImpl<>(dtos, pageable, dtos.size());
        }

        // default case with pageable query
        return authorRepository.findAll(pageable).map(AuthorMapper::toDto);
    }

    @Override
    public AuthorDto update(Long id, AuthorDto dto) {
        Author existing = authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + id));
        existing.setAuthorName(dto.getAuthorName());
        return AuthorMapper.toDto(authorRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        authorRepository.deleteById(id);
    }
}