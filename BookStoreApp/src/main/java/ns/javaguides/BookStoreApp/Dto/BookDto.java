package ns.javaguides.BookStoreApp.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDto {
    private Long id;
    private String bookTitle;
    private double bookPrice;
    private Long authorId;
    private String authorName;
}
