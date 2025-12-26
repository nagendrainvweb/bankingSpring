package com.avtechky.banking.service;

import com.avtechky.banking.data.*;
import com.avtechky.banking.entity.PostCommentEntity;
import com.avtechky.banking.entity.PostEntity;
import com.avtechky.banking.entity.PostLikeEntity;
import com.avtechky.banking.entity.User;
import com.avtechky.banking.mapper.PostMapper;
import com.avtechky.banking.mapper.UserMapper;
import com.avtechky.banking.repository.PostCommentRepository;
import com.avtechky.banking.repository.PostLikeRepository;
import com.avtechky.banking.repository.PostRepository;
import com.avtechky.banking.repository.UserRepository;
import com.avtechky.banking.utils.FileUploadHelper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final PostLikeRepository postLikeRepository;
    private final PostCommentRepository postCommentRepository;
    private final UserRepository userRepository;

    private final String CACHE_MANGER_POST = "post";
    private final String CACHE_MANGER_POSTS = "posts";

    @Caching(
            put = { @CachePut(cacheNames = CACHE_MANGER_POST, key = "#result.id")},
            evict = {@CacheEvict(cacheNames = CACHE_MANGER_POSTS, allEntries = true)}
    )
    public PostDto createPost(String title, String description, String content, MultipartFile image) {
        try {
            String fileName = "";
            if(!image.isEmpty()){
                File uploadDir = FileUploadHelper.getUploadFileDir();
                 fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
                File uploadFile =  new File(FileUploadHelper.getUploadDirPath() + File.separator+ fileName);
                image.transferTo(uploadFile);
            }

            PostDto postDto = new PostDto();
            postDto.setTitle(title);
            postDto.setDescription(description);
            postDto.setContent(content);

            if(!fileName.isEmpty()){
                postDto.setImage("/"+FileUploadHelper.ROOT_UPLOAD_PATH+"/"+ fileName);
            }
            final PostEntity postEntity = PostMapper.mapToEntity(postDto);
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            postEntity.setCreatedBy(user.getId());
            postEntity.setUpdatedBy(user.getId());
            postEntity.setDeleted(false);
            final PostEntity savedPost = postRepository.save(postEntity);
            return PostMapper.mapToDto(postEntity, getPostLike(postEntity, user), getPostComments(postEntity), getUserById(postEntity.getCreatedBy()) );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Caching(
            put = { @CachePut(cacheNames = CACHE_MANGER_POST ,key = "#result.id")},
            evict = {@CacheEvict(cacheNames = CACHE_MANGER_POSTS, allEntries = true)}
    )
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
            existingPost =  postRepository.save(existingPost);
            final PostDto savedPost = PostMapper.mapToDto(existingPost, getPostLike(existingPost, currentUser), getPostComments(existingPost), getUserById(existingPost.getCreatedBy()) );
            return savedPost;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
        }

    @Cacheable(cacheNames = CACHE_MANGER_POSTS)
    public List<PostDto> getAllPosts() {
        try {
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            final List<PostEntity> postEntities = postRepository.findAllByDeletedIsFalse(Sort.by(Sort.Direction.DESC, "createdAt"));
            List<PostDto> postDtos = new ArrayList<>();
            postEntities.forEach(postEntity -> {
                PostDto postDto = PostMapper.mapToDto(postEntity, getPostLike(postEntity, user), getPostComments(postEntity), getUserById(postEntity.getCreatedBy()) );
                postDtos.add(postDto);
            });
            return postDtos;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public List<PostDto> getCurrentUserPosts() {
        try{
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
            List<PostEntity> posts = postRepository.findAllByCreatedByAndDeletedIsFalse(user.getId(), sort);
            List<PostDto> postDtos = new ArrayList<>();
            posts.forEach(postEntity -> {
                PostDto dto = PostMapper.mapToDto(postEntity, getPostLike(postEntity, user), getPostComments(postEntity) , UserMapper.entityToDto(user) );
                postDtos.add(dto);
            });
            return postDtos;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public PostLikeEntity getPostLike(PostEntity postEntity, User user) {
        try {
            final Optional<List<PostLikeEntity>> postLikeEntity = postLikeRepository.findByPostAndUser(postEntity, user);
            if (postLikeEntity.isPresent() && !postLikeEntity.get().isEmpty()) {
                return  postLikeEntity.get().getLast();
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<PostCommentDto> getPostComments(PostEntity postEntity) {
        try {
            final Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
            final Optional<List<PostCommentEntity>> postCommentEntities = postCommentRepository.findByPost(postEntity, sort);
            if (postCommentEntities.isPresent() && !postCommentEntities.get().isEmpty()) {
                List<PostCommentDto> postCommentDtos = new ArrayList<>();

                 postCommentEntities.get().reversed().forEach(postCommentEntity -> {
                     postCommentDtos.add(PostMapper.commentEntityToDto(postCommentEntity, UserMapper.entityToDto(postCommentEntity.getUser())));
                 });
                 return postCommentDtos;
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return new ArrayList<>();
    }

    public UserDto getUserById(Long id) {
        try {
            final User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
            return UserMapper.entityToDto(user);
        }catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Caching(
            evict = {
                    @CacheEvict(cacheNames = CACHE_MANGER_POSTS, allEntries = true),
                    @CacheEvict(cacheNames = CACHE_MANGER_POST, key = "#id")
            }
    )
    public MessageDto deletePost(Long id) {
        try {
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            PostEntity existingPost = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
            existingPost.setDeleted(true);
            existingPost.setDeletedBy(user.getId());
            postRepository.save(existingPost);
            return new MessageDto("Post deleted Successfully") ;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @CacheEvict(cacheNames = "posts", allEntries = true)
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
                PostDto postDto = PostMapper.mapToDto(savedPost, getPostLike(savedPost, user), getPostComments(savedPost), getUserById(savedPost.getId()) );
                savedPostDtos.add(postDto);
            });
            return savedPostDtos;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Cacheable(cacheNames = CACHE_MANGER_POST)
    public PostDto getPost(Long id) {
        try{
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            PostEntity postEntity  = postRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + id));
            return PostMapper.mapToDto(postEntity, getPostLike(postEntity, user), getPostComments(postEntity), getUserById(postEntity.getId()) );
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Caching(
            evict = {
                    @CacheEvict(cacheNames = CACHE_MANGER_POST, key = "#postLikeDto.postId"),
                    @CacheEvict(cacheNames = CACHE_MANGER_POSTS, allEntries = true),
            }
    )
    public MessageDto setPostLike(PostLikeDto postLikeDto) {
        try{
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            final PostEntity postEntity = postRepository.findById(postLikeDto.getPostId()).orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + postLikeDto.getPostId()));
            PostLikeEntity postLikeEntity = new PostLikeEntity();
            postLikeEntity.setUser(user);
            postLikeEntity.setPost(postEntity);
            postLikeEntity.setLiked(postLikeDto.getIsLiked());
            postLikeRepository.save(postLikeEntity);
            return  new MessageDto("Post Like Successfully");
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Caching(
            evict = {
                    @CacheEvict(cacheNames = CACHE_MANGER_POST, key = "#postCommentDto.postId"),
                    @CacheEvict(cacheNames = CACHE_MANGER_POSTS, allEntries = true),
            }
    )
    public MessageDto postComment(PostCommentDto postCommentDto) {
        try{
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            final PostEntity existingPost = postRepository.findById(postCommentDto.getPostId()).orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + postCommentDto.getPostId()));
            PostCommentEntity postCommentEntity = new PostCommentEntity();
            postCommentEntity.setUser(user);
            postCommentEntity.setPost(existingPost);
            postCommentEntity.setComment(postCommentDto.getComment());
            postCommentRepository.save(postCommentEntity);
            return new MessageDto("Post Comment Successfully");
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Caching(
            evict = {
                    @CacheEvict(cacheNames = CACHE_MANGER_POSTS, allEntries = true),
            }
    )
    public MessageDto updatePostComment(PostCommentDto postCommentDto) {
        try{
            final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            final PostCommentEntity existingComment = postCommentRepository.findById(postCommentDto.getCommentId()).orElseThrow(()-> new EntityNotFoundException("Comment not found with id: " + postCommentDto.getCommentId()));
            if(existingComment.getId() != user.getId()) {
                throw new EntityNotFoundException("Post comment not found with user id: " + user.getId());
            }
            existingComment.setComment(postCommentDto.getComment());
            postCommentRepository.save(existingComment);
            return new MessageDto("Post Comment Successfully");
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
