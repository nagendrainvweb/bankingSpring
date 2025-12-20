package com.avtechky.banking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "like_post",
        indexes = {
                @Index(name = "idx_like_post_user_id", columnList = "user_id"),
                @Index(name = "idx_like_post_post_id", columnList = "post_id")
        }
)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PostLikeEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "post_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_like_post_user")
    )
    private PostEntity post;
    private boolean isLiked;
}
