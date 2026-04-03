package com.jwt.oauth.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jwt.oauth.entity.UserInfoEntity;

@Repository
public interface UserInfoRepository extends JpaRepository<UserInfoEntity,Long>{
	
	@Query("SELECT c FROM UserInfoEntity c WHERE c.employeeCode = :employeeCode")
	Optional<UserInfoEntity> findUserDetailsByEmployeeCode(@Param("employeeCode") String employeeCode);
	
	Optional<UserInfoEntity> findByEmployeeCode(String employeeCode);
}