package com.rest.api.mvc.repository;

import com.rest.api.mvc.model.entity.user.UserEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    UserEntity findByUsername(String username);
    UserEntity findByEmail(String email);
    List<UserEntity> findByUsernameContaining(String keyword, Pageable pageable);
    List<UserEntity> findByMetaVisible(String visible, Pageable pageable);
    List<UserEntity> findByMetaVisibleAndUsernameContaining(String visible, String keyword, Pageable pageable);
}