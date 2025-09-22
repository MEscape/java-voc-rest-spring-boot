package com.rest.api.mvc.repository;

import com.rest.api.mvc.model.entity.common.KeywordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KeywordRepository extends JpaRepository<KeywordEntity, Integer>  {
    Optional<KeywordEntity> findByKeyword(String name);
}
