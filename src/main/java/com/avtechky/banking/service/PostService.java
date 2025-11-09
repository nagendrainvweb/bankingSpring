package com.avtechky.banking.service;

import com.avtechky.banking.data.PostDto;
import com.avtechky.banking.entity.PostEntity;
import com.avtechky.banking.entity.User;
import com.avtechky.banking.mapper.PostMapper;
import com.avtechky.banking.repository.PostRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public PostDto createPost(PostDto postDto) {
        try {
            final PostEntity postEntity = PostMapper.mapToEntity(postDto);
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            if (postEntity.getCreatedBy() == null) {
                postEntity.setCreatedBy(user.getId());
            }
            postEntity.setUpdatedBy(user.getId());
            final PostEntity savedPost = postRepository.save(postEntity);
            return PostMapper.mapToDto(savedPost);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public PostDto updatePost(Long id, PostDto postDto) {
        try {
            PostEntity existingPost = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
            User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            existingPost.setTitle(postDto.getTitle());
            existingPost.setDescription(postDto.getDescription());
            existingPost.setContent(postDto.getContent());

            existingPost.setUpdatedBy(currentUser.getId());
            existingPost.setImage(postDto.getImage());
            final PostDto savedPost = PostMapper.mapToDto(postRepository.save(existingPost));
            return savedPost;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
        }


    public List<PostDto> getAllPosts() {
        try {
            final List<PostEntity> postEntities = postRepository.findAll();
            List<PostDto> postDtos = new ArrayList<>();
            postEntities.forEach(postEntity -> {
                PostDto postDto = PostMapper.mapToDto(postEntity);
                postDtos.add(postDto);
            });
            return postDtos;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Void deletePost(Long id) {
        try {
            PostEntity existingPost = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
            postRepository.delete(existingPost);
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<PostDto> createMultiplePost(List<PostDto> posts) {
        try {
            List<PostEntity> postEntities = new ArrayList<>();
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            for (PostDto postDto : posts) {
                PostEntity postEntity = PostMapper.mapToEntity(postDto);
                postEntity.setCreatedBy(user.getId());
                postEntities.add(postRepository.save(postEntity));
            }
            List<PostEntity> savedPosts = postRepository.saveAll(postEntities);
            List<PostDto> savedPostDtos = new ArrayList<>();
            savedPosts.forEach(savedPost -> {
                PostDto postDto = PostMapper.mapToDto(savedPost);
                savedPostDtos.add(postDto);
            });
            return savedPostDtos;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public PostDto getPost(Long id) {
        try{
            PostEntity postEntity  = postRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + id));
            return PostMapper.mapToDto(postEntity);
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
