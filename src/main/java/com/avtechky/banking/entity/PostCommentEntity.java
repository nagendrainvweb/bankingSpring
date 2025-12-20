package com.avtechky.banking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "post_comments")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PostCommentEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String comment;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "post_id",
            nullable = false
    )
    private PostEntity post;
}
