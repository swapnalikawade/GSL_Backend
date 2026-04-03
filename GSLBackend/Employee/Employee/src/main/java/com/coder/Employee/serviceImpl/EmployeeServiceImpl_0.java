/*
**************************************************************************************
* Program Name  : EmployeeServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : Service implementation for Employee module.
**************************************************************************************
*/

package com.coder.Employee.serviceImpl;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.Employee.model.Employee;
import com.coder.Employee.model.SaveEmployeeResponse;
import com.coder.Employee.repository.EmployeeRepository;
import com.coder.Employee.service.EmployeeService;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
	
    @Autowired
    private final EmployeeRepository employeeRepository;

    /* FETCH SINGLE EMPLOYEE */
    @Override
    public Employee getSingleEmployee(String employeeId) {

        return employeeRepository
                .findById(employeeId)
                .orElseThrow(() ->
                        new NoSuchElementException("Employee Records Do Not Exist!"));
    }
    
    /* FETCH SINGLE EMPLOYEE BY EMPLOYEE CODE */
    @Override
    public Employee getSingleEmployeeByEmployeeCode(String employeeCode) {

        return employeeRepository
                .findByEmployeeCode(employeeCode)
                .orElseThrow(() ->
                        new NoSuchElementException("Employee Records Do Not Exist!"));
    }
    
    /* FETCH ALL EMPLOYEE */
    @Override
    public List<Employee> fetchAllEmployee(){
    	return employeeRepository.findAll();
    }

    /* FETCH ALL EMPLOYEES LOGIN-WISE */
    @Override
    public List<Employee> getAllEmployeeByLoginId(String loginId) {
        return employeeRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE EMPLOYEES
     * ID FORMAT: EMP/2026/001
     */
    @Override
    public SaveEmployeeResponse saveAllEmployee(List<Employee> employees) {

        String prefix = "EMP";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<Employee> saveToEmployee = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                employeeRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;

        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);  // EMP/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        /* Generate ID + Check Duplicate */
        for (Employee emp : employees) {

            boolean exists =
                    employeeRepository
                            .checkDuplicateRecords(emp.getEmployeeName(), emp.getLoginId())
                            .isPresent();

            if (exists) {
                duplicateMessages.add(
                        "Employee already exists: " + emp.getEmployeeName()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            emp.setEmployeeId(idPrefix + formattedNumber);
            saveToEmployee.add(emp);
        }

        List<Employee> saved = employeeRepository.saveAll(saveToEmployee);

        return new SaveEmployeeResponse(saved, duplicateMessages);
    }

    /* UPDATE SINGLE EMPLOYEE */
    @Override
    public Employee update(String employeeId, Employee employee) {

        Employee employeeDb = employeeRepository.findById(employeeId).orElseThrow(() -> new NoSuchElementException("Employee Records Do Not Exist!"));
        employeeDb.setEmployeeCode(employee.getEmployeeCode());
        employeeDb.setEmployeeName(employee.getEmployeeName());
        employeeDb.setEmployeeDOB(employee.getEmployeeDOB());
        employeeDb.setEmployeeAge(employee.getEmployeeAge());
        employeeDb.setEmployeeMarriedStatus(employee.getEmployeeMarriedStatus());
        employeeDb.setEmployeeGender(employee.getEmployeeGender());
        employeeDb.setEmployeeEmail(employee.getEmployeeEmail());
        employeeDb.setEmployeeContact(employee.getEmployeeContact());
        employeeDb.setEmployeeAddress(employee.getEmployeeAddress());
        employeeDb.setEmployeeCity(employee.getEmployeeCity());
        employeeDb.setEmployeeState(employee.getEmployeeState());
        employeeDb.setEmployeePinCode(employee.getEmployeePinCode());
        employeeDb.setEmployeeCountry(employee.getEmployeeCountry());
        employeeDb.setEmployeeReligion(employee.getEmployeeReligion());
        employeeDb.setDepartmentId(employee.getDepartmentId());
        employeeDb.setDesignationId(employee.getDesignationId());
        employeeDb.setEmployeeStatus(employee.getEmployeeStatus());
        employeeDb.setEmployeeCreatedDate(employee.getEmployeeCreatedDate());
        employeeDb.setLoginId(employee.getLoginId());

        return employeeRepository.saveAndFlush(employeeDb);
    }

    /* DELETE MULTIPLE EMPLOYEES */
    @Override
    public boolean multipleDelete(List<String> employeeIds) {
        employeeRepository.deleteAllById(employeeIds);
        return true;
    }
}