/*
**************************************************************************************
* Program Name  : EmployeeService.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : Service interface for Employee module.
*                 Defines business operations for Employee management.
**************************************************************************************
*/

package com.coder.Employee.service;

import java.util.List;

import com.coder.Employee.model.Employee;
import com.coder.Employee.model.SaveEmployeeResponse;

public interface EmployeeService {	
	
	/* FETCH SINGLE EMPLOYEE */
	Employee getSingleEmployee(String employeeId);
    
    /* FETCH SINGLE EMPLOYEE BY EMPLOYEE CODE */
    Employee getSingleEmployeeByEmployeeCode(String employeeCode);
    
    /* FETCH ALL EMPLOYEE */
    List<Employee> fetchAllEmployee();

    /* FETCH ALL EMPLOYEES LOGIN-WISE */
    List<Employee> getAllEmployeeByLoginId(String loginId);

    /*
     * SAVE MULTIPLE EMPLOYEES AT ONE TIME
     * ID FORMAT: EMP/2026/001
     */
    SaveEmployeeResponse saveAllEmployee(List<Employee> employees);

    /* UPDATE SINGLE EMPLOYEE */
    Employee update(String employeeId, Employee employee);

    /* DELETE MULTIPLE EMPLOYEES */
    boolean multipleDelete(List<String> employeeIds);
}