package com.avtechky.banking.data;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PostCommentDto {
    private Long postId;
    private Long commentId;
    private String comment;
    private UserDto user;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
