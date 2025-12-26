package com.avtechky.banking.mapper;

import com.avtechky.banking.data.*;
import com.avtechky.banking.entity.*;

import java.util.ArrayList;
import java.util.List;

public class PostMapper {
    public static PostEntity mapToEntity(PostDto postDto) {
        return  PostEntity.builder().id(postDto.getId())
                        .title(postDto.getTitle())
                                .content(postDto.getContent())
                                        .description(postDto.getDescription())
                                                .image(postDto.getImage())
                                                        .build();

    }

    public static PostDto mapToDto(PostEntity postEntity, PostLikeEntity postLikeEntity, List<PostCommentDto> commentDtoList, UserDto user) {
        return new PostDto(
                postEntity.getId(),
                postEntity.getTitle(),
                postEntity.getDescription(),
                postEntity.getContent(),
                postEntity.getImage(),
                postEntity.getCreatedBy(),
                postEntity.getUpdatedBy() == null ? postEntity.getCreatedBy() : postEntity.getUpdatedBy(),
                user,
                postEntity.getCreatedAt(),
                postEntity.getUpdatedAt(),
                likeMapToDto(postLikeEntity),
                commentDtoList
        );
    }

    public static PostLikeDto likeMapToDto(PostLikeEntity postLikeEntity) {
        if(postLikeEntity == null) return null;
        return new PostLikeDto(
                postLikeEntity.getPost().getId(),
                postLikeEntity.isLiked(),
                postLikeEntity.getId()
        );
    }

    public static PostCommentDto commentEntityToDto(PostCommentEntity postCommentEntity, UserDto user) {
        return PostCommentDto.builder()
                .commentId(postCommentEntity.getId())
                .comment(postCommentEntity.getComment())
                .postId(postCommentEntity.getPost().getId())
                .createdAt(postCommentEntity.getCreatedAt())
                .updatedAt(postCommentEntity.getUpdatedAt())
                .user(user)
                .build();
    }
}
