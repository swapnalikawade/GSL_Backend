package com.coder.department.service;

import java.util.List;

import com.coder.department.model.DepartmentEntity;
import com.coder.department.model.SaveDepartmentResponse;

public interface DepartmentService {
	
	/* FETCH ALL DEPARTMENT */
	List<DepartmentEntity> fetchAllDepartment();
	
	/* FETCH ALL DEPARTMENT RECORDS BY COMPANY ID */
	List<DepartmentEntity> fetchAllDepartmentByCompany(String headCompanyId);
	
	/* FETCH THE SINGAL DEPARTMENT BY DEPARTMENT ID AND COMPANY ID */
	DepartmentEntity getSingalDepartment(String departmentId);
	
	/*
	 * SAVE THE MULTIPAL RECORDS AT ONE TIME AND AUTOMATICALLY GENERATE THE DEPARTMENT ID
	 * BY DEP, YEARS AND CODE FOR EXAMPLE DEP/2026/001
	 */
	SaveDepartmentResponse saveAllDepartment(List<DepartmentEntity> department);
	
	/* UPDATE SINGAL DEPARTMENT DEPARTMENT ID AND COMPANY ID */
	DepartmentEntity update(String departmentId, DepartmentEntity departmentEntity);
	
	/* MULTIPAL RECORDS DELETE AT ONE TIME BY DEPARTMENTID LIST*/
	boolean deleteMultipleDepartments(List<String> departmentId);
}
