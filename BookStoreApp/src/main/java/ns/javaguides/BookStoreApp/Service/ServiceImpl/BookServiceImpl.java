package ns.javaguides.BookStoreApp.Service.ServiceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ns.javaguides.BookStoreApp.Dto.BookDto;
import ns.javaguides.BookStoreApp.Entity.Author;
import ns.javaguides.BookStoreApp.Entity.Book;
import ns.javaguides.BookStoreApp.Mapper.BookMapper;
import ns.javaguides.BookStoreApp.Repository.AuthorRepository;
import ns.javaguides.BookStoreApp.Repository.BookRepository;
import ns.javaguides.BookStoreApp.Service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public BookDto create(BookDto dto) {
        Author author = null;
        if(dto.getAuthorId()!=null){
            author = authorRepository.findById(dto.getAuthorId())
                    .orElseThrow(() -> new IllegalArgumentException("Author not found: "+dto.getAuthorId()));
        }
        Book saved = bookRepository.save(BookMapper.toEntity(dto, author));
        return BookMapper.toDto(saved);
    }

    @Override
    @Transactional
    public BookDto getById(Long id) {
        return bookRepository.findById(id)
                .map(BookMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: "+id));
    }

    @Override
    @Transactional
    public Page<BookDto> list(String title, String authorName, Double minPrice, Double maxPrice, Pageable pageable) {

        return bookRepository.findAll( pageable).map(BookMapper::toDto);
    }

    @Override
    public BookDto update(Long id, BookDto dto) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: "+id));
        existing.setBookTitle(dto.getBookTitle());
        existing.setBookPrice(dto.getBookPrice());
        if(dto.getAuthorId()!=null){
            Author author = authorRepository.findById(dto.getAuthorId())
                    .orElseThrow(() -> new IllegalArgumentException("Author not found: "+dto.getAuthorId()));
            existing.setAuthor(author);
        }
        return BookMapper.toDto(bookRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}
