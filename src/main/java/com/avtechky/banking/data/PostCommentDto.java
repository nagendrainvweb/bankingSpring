package com.avtechky.banking.data;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PostCommentDto {
    private Long postId;
    private Long commentId;
    private String comment;
}
