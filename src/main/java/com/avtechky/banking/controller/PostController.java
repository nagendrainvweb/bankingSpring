package com.avtechky.banking.controller;

import com.avtechky.banking.data.MessageDto;
import com.avtechky.banking.data.PostCommentDto;
import com.avtechky.banking.data.PostDto;
import com.avtechky.banking.data.PostLikeDto;
import com.avtechky.banking.entity.PostEntity;
import com.avtechky.banking.entity.PostLikeEntity;
import com.avtechky.banking.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

//    private String title;
//    private String description;
//    private String content;
//    private String image;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PostDto> createPost(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("content") String content,
            @RequestParam("image") MultipartFile image
    ) {
        return ResponseEntity.ok(postService.createPost(title, description, content, image));
    }

    @PostMapping("/createAll")
    public ResponseEntity<List<PostDto>> posts(@RequestBody List<PostDto> posts) {
        return ResponseEntity.ok(postService.createMultiplePost(posts));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(@PathVariable Long id, @RequestBody PostDto postDto) {
        return ResponseEntity.ok(postService.updatePost(id, postDto));
    }

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPost(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPost(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageDto> deletePost(@PathVariable Long id) {

        return ResponseEntity.ok(postService.deletePost(id));
    }

    @PostMapping("/like")
    public ResponseEntity<MessageDto> setPostLike(@RequestBody PostLikeDto postLikeDto) {
        return ResponseEntity.ok(postService.setPostLike(postLikeDto));
    }

    @PostMapping("/comment")
    public ResponseEntity<MessageDto> postComment(@RequestBody PostCommentDto postCommentDto) {
        return ResponseEntity.ok(postService.postComment(postCommentDto));
    }

    @PutMapping("/comment")
    public ResponseEntity<MessageDto> updatePostComment(@RequestBody PostCommentDto postCommentDto) {
        return ResponseEntity.ok(postService.updatePostComment(postCommentDto));
    }

    @GetMapping("/me")
    public ResponseEntity<List<PostDto>> getCurrentUserPosts() {
        return ResponseEntity.ok(postService.getCurrentUserPosts());

    }

}
