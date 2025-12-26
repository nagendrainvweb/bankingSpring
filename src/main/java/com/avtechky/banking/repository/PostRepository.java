package com.avtechky.banking.repository;

import com.avtechky.banking.data.PostDto;
import com.avtechky.banking.entity.PostEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<PostEntity, Long> {

     List<PostEntity> findAllByCreatedByAndDeletedIsFalse(Long createdBy, Sort sort);

     List<PostEntity> findAllByDeletedIsFalse(Sort sort);
}
