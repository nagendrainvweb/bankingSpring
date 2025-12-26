package com.avtechky.banking.data;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PostLikeDto {
    private Long postId;
    private Boolean isLiked;
    private Long likesId;
}
