package ns.javaguides.BookStoreApp.Controller;


import lombok.RequiredArgsConstructor;
import ns.javaguides.BookStoreApp.Dto.AuthorDto;
import ns.javaguides.BookStoreApp.Service.AuthorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorDto> create(@RequestBody AuthorDto dto){
        return new ResponseEntity<>(authorService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public AuthorDto get(@PathVariable Long id){
        return authorService.getById(id);
    }

    @GetMapping
    public Page<AuthorDto> list(@RequestParam(required = false) String name,
                                @PageableDefault(size = 10, sort = "authorName") Pageable pageable){
        return authorService.list(name, pageable);
    }

    @PutMapping("/{id}")
    public AuthorDto update(@PathVariable Long id, @RequestBody AuthorDto dto){
        return authorService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        authorService.delete(id);
    }
}
