package com.avtechky.banking.mapper;

import com.avtechky.banking.data.AccountDto;
import com.avtechky.banking.data.PostCommentDto;
import com.avtechky.banking.data.PostDto;
import com.avtechky.banking.data.PostLikeDto;
import com.avtechky.banking.entity.Account;
import com.avtechky.banking.entity.PostCommentEntity;
import com.avtechky.banking.entity.PostEntity;
import com.avtechky.banking.entity.PostLikeEntity;

import java.util.ArrayList;
import java.util.List;

public class PostMapper {
    public static PostEntity mapToEntity(PostDto postDto) {
        return new PostEntity(
                postDto.getId(),
                postDto.getTitle(),
                postDto.getDescription(),
                postDto.getContent(),
                postDto.getImage(),
                postDto.getCreatedBy(),
                postDto.getUpdatedBy()
        );
    }

    public static PostDto mapToDto(PostEntity postEntity, PostLikeEntity postLikeEntity, List<PostCommentEntity> commentEntityList) {
        return new PostDto(
                postEntity.getId(),
                postEntity.getTitle(),
                postEntity.getDescription(),
                postEntity.getContent(),
                postEntity.getImage(),
                postEntity.getCreatedBy(),
                postEntity.getUpdatedBy(),
                postEntity.getCreatedAt(),
                postEntity.getUpdatedAt(),
                likeMapToDto(postLikeEntity),
                commentMapToDto(commentEntityList)
        );
    }

    public static List<PostCommentDto> commentMapToDto(List<PostCommentEntity> postCommentEntityList) {
        if (postCommentEntityList == null || postCommentEntityList.isEmpty()) {
            return new ArrayList<>();
        }
        List<PostCommentDto> postCommentDtoList = new ArrayList<>();
        for (PostCommentEntity postCommentEntity : postCommentEntityList) {
            postCommentDtoList.add(new PostCommentDto(postCommentEntity.getPost().getId(),  postCommentEntity.getId(),postCommentEntity.getComment()));
        }
        return postCommentDtoList;
    }

    public static PostLikeDto likeMapToDto(PostLikeEntity postLikeEntity) {
        if(postLikeEntity == null) return null;
        return new PostLikeDto(
                postLikeEntity.getPost().getId(),
                postLikeEntity.isLiked(),
                postLikeEntity.getId()
        );
    }
}
