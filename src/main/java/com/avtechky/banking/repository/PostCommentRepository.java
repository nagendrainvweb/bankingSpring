package com.avtechky.banking.repository;

import com.avtechky.banking.entity.PostCommentEntity;
import com.avtechky.banking.entity.PostEntity;
import com.avtechky.banking.entity.PostLikeEntity;
import com.avtechky.banking.entity.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostCommentRepository extends JpaRepository<PostCommentEntity, Long> {

    public Optional<List<PostCommentEntity>> findByPostAndUser(PostEntity post, User user);

    public Optional<PostCommentEntity> findByUser(User user);
    public Optional<List<PostCommentEntity>> findByPost(PostEntity post, Sort sort);
}
