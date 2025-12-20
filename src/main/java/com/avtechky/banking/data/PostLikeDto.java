package com.avtechky.banking.data;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PostLikeDto {
    private Long postId;
    private boolean isLiked;
    private Long likesId;
}
