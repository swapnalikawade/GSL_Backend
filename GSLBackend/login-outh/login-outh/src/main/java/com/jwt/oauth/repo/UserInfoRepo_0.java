package com.jwt.oauth.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwt.oauth.entity.UserInfoEntity;

import java.util.Optional;

/**
 * @author atquil
 */
//@Repository
//public interface UserInfoRepo extends JpaRepository<UserInfoEntity,Long> {
//    Optional<UserInfoEntity> findByEmployeeCode(String employeeCode);
//}

@Repository
public interface UserInfoRepo extends JpaRepository<UserInfoEntity, Long> {
    Optional<UserInfoEntity> findByEmployeeCode(String empCode);
}