/*
**************************************************************************************
* Program Name  : EmployeeController.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : REST Controller for Employee module.
**************************************************************************************
*/

package com.coder.Employee.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.NoSuchElementException;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coder.Employee.model.Employee;
import com.coder.Employee.model.SaveEmployeeResponse;
import com.coder.Employee.service.EmployeeService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee_service")
public class EmployeeController {

	@Autowired
    private final EmployeeService employeeService;

    /* FETCH SINGLE EMPLOYEE */
    @GetMapping("/singal/{prefix}/{year}/{code}")
    public ResponseEntity<?> getSingleEmployee(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {

        try {
            String employeeId = prefix + "/" + year + "/" + code;

            Employee employee =
                    employeeService.getSingleEmployee(employeeId);

            return ResponseEntity.ok(employee);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    /* FETCH SINGLE EMPLOYEE CODE FOR LOGIN */
    @GetMapping("/username/{employeeCode}")
    public ResponseEntity<?> getSingleEmployee(
            @PathVariable String employeeCode) {

        try {
            Employee employee =
                    employeeService.getSingleEmployeeByEmployeeCode(employeeCode);

            return ResponseEntity.ok(employee);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    /* FETCH ALL EMPLOYEE */
    @GetMapping("/fetch-all-employee")
    public ResponseEntity<List<Employee>> fetchAllRecords(){
    	try {
    		List<Employee> result = employeeService.fetchAllEmployee();
    		return new ResponseEntity<List<Employee>>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<Employee>>(HttpStatus.NOT_FOUND);
    	}
    }

    /* FETCH ALL EMPLOYEES BY LOGIN ID */
    @GetMapping("/all/{prefix}/{year}/{code}")
    public ResponseEntity<List<Employee>> getAllEmployeeByLoginId(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {
    	
    	String loginId = prefix + "/" + year + "/" + code;

        List<Employee> result =
                employeeService.getAllEmployeeByLoginId(loginId);

        return ResponseEntity.ok(result);
    }

    /* SAVE MULTIPLE EMPLOYEES */
    @PostMapping("/saveAll")
    public ResponseEntity<SaveEmployeeResponse> saveAllEmployees(
            @RequestBody List<Employee> employeeList) {

        SaveEmployeeResponse result =
                employeeService.saveAllEmployee(employeeList);

        return ResponseEntity.ok(result);
    }

    /* UPDATE SINGLE EMPLOYEE */
    @PutMapping("/update/{prefix}/{year}/{code}")
    public ResponseEntity<?> updateEmployee(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @RequestBody Employee employee) {

        try {
            String employeeId = prefix + "/" + year + "/" + code;

            Employee updated =
                    employeeService.update(employeeId, employee);

            return ResponseEntity.ok(updated);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    /* DELETE MULTIPLE EMPLOYEES */
    @PostMapping("/delete-multiple-employee")
    public ResponseEntity<Boolean> deleteMultipleEmployees(
            @RequestBody List<String> employeeIds) {

        boolean result =
                employeeService.multipleDelete(employeeIds);

        return ResponseEntity.ok(result);
    }
}