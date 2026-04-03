/*
**************************************************************************************
* Program Name  : EmployeeRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : Repository interface for Employee module.
**************************************************************************************
*/

package com.coder.Employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.Employee.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {

    /* FETCH SINGLE EMPLOYEE BY ID AND LOGIN ID */
    Optional<Employee> findByEmployeeIdAndLoginId(
            String employeeId,
            String loginId
    );
    
    /* FETCH SINGLE EMPLOYEE CODE */
    Optional<Employee> findByEmployeeCode(
            String employeeCode
    );

    /* FIND LAST EMPLOYEE ID FOR AUTO GENERATION */
    @Query("""
        SELECT e.employeeId
        FROM Employee e
        WHERE e.employeeId LIKE CONCAT(:prefix, '%')
        ORDER BY e.employeeId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /* FIND ALL EMPLOYEES LOGIN-WISE */
    List<Employee> findAllByLoginId(String loginId);

    /* CHECK DUPLICATE EMPLOYEE NAME LOGIN-WISE */
    @Query("""
        SELECT e FROM Employee e
        WHERE e.employeeName = :employeeName
        AND e.loginId = :loginId
    """)
    Optional<Employee> checkDuplicateRecords(
            @Param("employeeName") String employeeName,
            @Param("loginId") String loginId
    );
}