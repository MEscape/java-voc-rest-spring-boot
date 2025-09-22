package com.rest.api.mvc.repository;

import com.rest.api.mvc.model.entity.user.MetaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MetaRepository extends JpaRepository<MetaEntity, Integer> {

}
