package com.rest.api.mvc.repository;

import com.rest.api.mvc.model.entity.unit.UnitCollectionEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnitCollectionRepository extends JpaRepository<UnitCollectionEntity, Integer> {
    List<UnitCollectionEntity> findById_UNID(int unid, Pageable pages);
    List<UnitCollectionEntity> findAllById_WID(int wid);
    UnitCollectionEntity findById_UNIDAndId_WID(int unid, int wid);
}
