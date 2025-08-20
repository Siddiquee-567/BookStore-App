package ns.javaguides.BookStoreApp.Controller;


import lombok.RequiredArgsConstructor;
import ns.javaguides.BookStoreApp.Dto.BookDto;
import ns.javaguides.BookStoreApp.Service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDto> create(@RequestBody BookDto dto){
        return new ResponseEntity<>(bookService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public BookDto get(@PathVariable Long id){
        return bookService.getById(id);
    }

    @GetMapping
    public Page<BookDto> list(@RequestParam(required = false) String title,
                              @RequestParam(required = false) String authorName,
                              @RequestParam(required = false) Double minPrice,
                              @RequestParam(required = false) Double maxPrice,
                              @PageableDefault(size = 10, sort = "bookTitle") Pageable pageable){
        return bookService.list(title, authorName, minPrice, maxPrice, pageable);
    }

    @PutMapping("/{id}")
    public BookDto update(@PathVariable Long id, @RequestBody BookDto dto){
        return bookService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        bookService.delete(id);
    }
}