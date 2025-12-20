package com.avtechky.banking.data;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PostDto {
    private Long id;
    private String title;
    private String description;
    private String content;
    private String image;
    private Long createdBy;
    private Long updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private PostLikeDto likes;
    private List<PostCommentDto> comments;
}
