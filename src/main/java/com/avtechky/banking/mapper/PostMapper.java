package com.avtechky.banking.mapper;

import com.avtechky.banking.data.AccountDto;
import com.avtechky.banking.data.PostDto;
import com.avtechky.banking.entity.Account;
import com.avtechky.banking.entity.PostEntity;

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

    public static PostDto mapToDto(PostEntity postEntity) {
        return new PostDto(
                postEntity.getId(),
                postEntity.getTitle(),
                postEntity.getDescription(),
                postEntity.getContent(),
                postEntity.getImage(),
                postEntity.getCreatedBy(),
                postEntity.getUpdatedBy(),
                postEntity.getCreatedAt(),
                postEntity.getUpdatedAt()
        );
    }
}
