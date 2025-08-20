package ns.javaguides.BookStoreApp.Dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorDto {
    private Long id;
    private String authorName;
    private List<Long> bookIds; // optional convenience
}
