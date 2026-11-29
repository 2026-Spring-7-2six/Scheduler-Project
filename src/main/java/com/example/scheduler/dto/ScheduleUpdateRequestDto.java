package com.example.scheduler.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor 
public class ScheduleUpdateRequestDto {
    @Size(max = 100, message = "제목은 100자 이내여야 합니다.")
    private String title;

    @Size(max = 50, message = "작성자명은 50자 이내여야 합니다.")
    private String author;

    @NotBlank(message = "비밀번호는 필수입니다.")
    @Size(max = 255, message = "비밀번호는 255자 이내여야 합니다.")
    private String password;

    @AssertTrue(message = "제목 또는 작성자명 중 하나는 입력해야 합니다.")
    public boolean isTitleOrAuthorProvided() {
        boolean hasTitle = title != null && !title.isBlank();
        boolean hasAuthor = author != null && !author.isBlank();
        return hasTitle || hasAuthor;
    }
}
