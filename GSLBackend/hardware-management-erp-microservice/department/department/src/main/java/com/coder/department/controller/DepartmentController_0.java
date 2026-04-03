package com.coder.department.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.coder.department.model.DepartmentEntity;
import com.coder.department.model.SaveDepartmentResponse;
import com.coder.department.service.DepartmentService;
import com.coder.department.serviceImpl.DepartmentServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/department_service")
@RequiredArgsConstructor
public class DepartmentController {
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private DepartmentServiceImpl departmentServiceImpl;
	
	/*
	 * GET THE SINGAL DEPRTMENT RECORDS BY DEPARTMENTIS AND HEAD COMPANY ID
	 */
	@GetMapping("/singal_records/{prefix}/{year}/{code}")
	public ResponseEntity<DepartmentEntity> getDepartmentSingleRecords(
			@PathVariable(name = "prefix") String prefix, //DEP/
			@PathVariable(name = "year") String year,  // 2026/
			@PathVariable(name = "code") String code // 001
			){
		try {
			String departmentId = prefix + "/" + year + "/" + code;
			DepartmentEntity departmentEntity = departmentService.getSingalDepartment(departmentId);
			return new ResponseEntity<DepartmentEntity>(departmentEntity,HttpStatus.OK);
		}
		catch(NoSuchElementException e) {
			return new ResponseEntity<DepartmentEntity>(HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("fetch-all-department")
	public ResponseEntity<List<DepartmentEntity>> fetchAllRecords(){
		try {
			List<DepartmentEntity> result = departmentService.fetchAllDepartment();
			return new ResponseEntity<List<DepartmentEntity>>(result,HttpStatus.OK);
		}catch(NoSuchElementException e) {
			return new ResponseEntity<List<DepartmentEntity>>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * FETCH ALL DEPARTMENT RECORDS BY COMPANY ID
	 */
	@GetMapping("/fetchAllDepartmentByHeadCompany/{prefix}/{year}/{code}")
	public ResponseEntity<List<DepartmentEntity>> getAllDepartmentWithCompany(
			@PathVariable(name = "prefix") String prefix, //DEP/
			@PathVariable(name = "year") String year,  // 2026/
			@PathVariable(name = "code") String code
			){
		try {
			   String loginId = prefix + "/" + year + "/" + code;
		       List<DepartmentEntity> result = departmentService.fetchAllDepartmentByCompany(loginId);
		       return new ResponseEntity<List<DepartmentEntity>>(result,HttpStatus.OK);
		}
		catch(NoSuchElementException e) {
			return new ResponseEntity<List<DepartmentEntity>>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * SAVE THE MULTIPAL RECORDS AT ONE TIME AND AUTOMATICALLY GENERATE THE DEPARTMENT ID
	 * BY DEP, YEARS AND CODE FOR EXAMPLE DEP/2026/001
	 */
	@PostMapping("/saveAll")
	public ResponseEntity<SaveDepartmentResponse> saveAllRecords(@RequestBody List<DepartmentEntity> department){
		try {
			SaveDepartmentResponse result = departmentService.saveAllDepartment(department);
			return new ResponseEntity<SaveDepartmentResponse>(result,HttpStatus.OK);
		}
		catch(NoSuchElementException e) {
			return new ResponseEntity<SaveDepartmentResponse>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * UPDATE SINGAL DEPARTMENT DEPARTMENT ID AND COMPANY ID
	 */
	@PutMapping("/update/{prefix}/{year}/{code}")
	public ResponseEntity<DepartmentEntity> updateRecords(
			@PathVariable(name = "prefix") String prefix,
			@PathVariable(name = "year") String year,
			@PathVariable(name = "code") String code,
			@RequestBody DepartmentEntity departmentEntity
			){
		try {
			String departmentId = prefix + "/" + year + "/" + code;
			DepartmentEntity departmentEntityDb = departmentService.update(departmentId,departmentEntity);
			return new ResponseEntity<DepartmentEntity>(departmentEntityDb,HttpStatus.OK);
		}
		catch(NoSuchElementException e) {
			return new ResponseEntity<DepartmentEntity>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * MULTIPAL DEPARTMENT RECORDS DELETE AT ONE TIME BY DEPARTMENTID LIST
	 */
	@PostMapping("/delete-multiple")
    public ResponseEntity<?> deleteMultipleDepartments(@RequestBody List<String> ids) {
        departmentService.deleteMultipleDepartments(ids);
        return ResponseEntity.ok("Departments deleted successfully");
    }
	
	/* IMPORT THE ALL DEPARTMENT INTO DEPARTMENT MODULE USING DEPARTMENT EXCEL */
	@PostMapping("/import")
    public ResponseEntity<?> importExcel(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is required");
        }
        try {
            List<DepartmentEntity> saved = departmentServiceImpl.importFromExcel(file);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Import failed: " + e.getMessage());
        }
    }
	
}
