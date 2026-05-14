package jp.co.metateam.library.model;

import java.security.Timestamp;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * 書籍マスタDTO
 */
@Getter
@Setter
public class BookMstDto {
   
     private Long id; 

    @NotEmpty(message = "ISBNは必須です")
    @Size(max = 13,message = "ISBNは13字以下にしてください")
    private String isbn;

    @NotEmpty(message = "書籍名は必須です")
    @Size(max = 255, message = "書籍名は255字以下にしてください")
    private String title;

    @NotEmpty(message = "削除日時を入力してください") 
    private String deletedAt;

    @NotEmpty(message = "書籍情報は必須です")
    private String bookMst;
}
