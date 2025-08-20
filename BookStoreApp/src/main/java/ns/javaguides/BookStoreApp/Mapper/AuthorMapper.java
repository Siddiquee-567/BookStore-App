package ns.javaguides.BookStoreApp.Mapper;

import ns.javaguides.BookStoreApp.Dto.AuthorDto;
import ns.javaguides.BookStoreApp.Entity.Author;

import java.util.stream.Collectors;

public class   AuthorMapper {
    public static AuthorDto toDto(Author a){
        if(a==null) return null;
        return AuthorDto.builder()
                .id(a.getId())
                .authorName(a.getAuthorName())
                .bookIds(a.getBooks()==null? null : a.getBooks().stream().map(b->b.getId()).collect(Collectors.toList()))
                .build();
    }

    public static Author toEntity(AuthorDto dto){
        if(dto==null) return null;
        Author a = new Author();
        a.setId(dto.getId());
        a.setAuthorName(dto.getAuthorName());
        return a;
    }
}
