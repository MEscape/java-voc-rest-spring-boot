package com.rest.api.mvc.repository;

import com.rest.api.mvc.model.entity.common.DictionaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DictionaryRepository extends JpaRepository<DictionaryEntity, Integer> {
}
