package com.avtechky.banking.repository;

import com.avtechky.banking.data.PostDto;
import com.avtechky.banking.entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<PostEntity, Long> {
}
