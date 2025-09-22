package com.rest.api.mvc.repository;

import com.rest.api.mvc.model.entity.unit.UnitEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnitRepository extends JpaRepository<UnitEntity, Integer>  {
    List<UnitEntity> findAllByOrderByStatsScoreDesc(Pageable pageable);
    List<UnitEntity> findByExceptionVisibleOrderByStatsScoreDesc(String visible, Pageable pageable);
    List<UnitEntity> findByNameContaining(String keyword, Pageable pageable);
    List<UnitEntity> findByExceptionVisibleAndNameContaining(String visible, String keyword, Pageable pageable);

}
