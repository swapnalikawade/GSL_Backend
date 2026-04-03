package com.coder.department.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.department.model.DepartmentEntity;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntity,String>{
	
	/* Fetch All Department Records By Head Company Id*/
	List<DepartmentEntity> findAllByLoginId(String loginId);
	
	/* Find The Current Max Department Id For Create A Unique Department Id */
	@Query("SELECT d.departmentId FROM DepartmentEntity d WHERE d.departmentId LIKE CONCAT(:prefix, '%') ORDER BY d.departmentId DESC")
	List<String> findTopByPrefix(@Param("prefix") String prefix);
	
	@Query(value = "SELECT department_id FROM department_info WHERE department_id LIKE :prefix ORDER BY department_id DESC LIMIT 1", nativeQuery = true)
    String findMaxDepartmentIdByPrefix(@Param("prefix") String prefix);
	
	/* Check The Dublicate Entry Records */
	Optional<DepartmentEntity> findByDepartmentName(String departmentName);
	
}
