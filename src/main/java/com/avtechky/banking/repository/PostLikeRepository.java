package com.avtechky.banking.repository;

import com.avtechky.banking.entity.PostEntity;
import com.avtechky.banking.entity.PostLikeEntity;
import com.avtechky.banking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostLikeRepository extends JpaRepository<PostLikeEntity, Long> {

    public Optional<List<PostLikeEntity>> findByPostAndUser(PostEntity post, User user);

    public Optional<PostLikeEntity> findByUser(User user);
    public Optional<PostLikeEntity> findByPost(PostEntity post);
}
