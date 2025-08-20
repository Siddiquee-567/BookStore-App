package ns.javaguides.BookStoreApp.Mapper;

import ns.javaguides.BookStoreApp.Dto.BookDto;
import ns.javaguides.BookStoreApp.Entity.Author;
import ns.javaguides.BookStoreApp.Entity.Book;

public class BookMapper {
    public static BookDto toDto(Book b){
        if(b==null) return null;
        return BookDto.builder()
                .id(b.getId())
                .bookTitle(b.getBookTitle())
                .bookPrice(b.getBookPrice())
                .authorId(b.getAuthor()!=null? b.getAuthor().getId(): null)
                .authorName(b.getAuthor()!=null? b.getAuthor().getAuthorName(): null)
                .build();
    }

    public static Book toEntity(BookDto dto, Author author){
        if(dto==null) return null;
        Book b = new Book();
        b.setId(dto.getId());
        b.setBookTitle(dto.getBookTitle());
        b.setBookPrice(dto.getBookPrice());
        b.setAuthor(author);
        return b;
    }
}
