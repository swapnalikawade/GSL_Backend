/*
**************************************************************************************
* Program Name  : Employee.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : Entity class for Employee module.
*                 This class represents employee master details used
*                 across asset management, user creation and call logging modules.
*
* Fields        : employeeId (PK),
*                 employeeCode,
*                 employeeName,
*                 gender,
*                 dateOfBirth,
*                 mobileNumber,
*                 departmentId,
*                 departmentName,
*                 designationId,
*                 designationName,
*                 employeeCreatedDate,
*                 role,
*                 status,
*                 loginId
*
* Called From   : EmployeeRepository, EmployeeServiceImpl
* Beans Accessed: N/A (Entity)
**************************************************************************************
*/
package com.coder.Employee.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employee_info")
public class Employee {
    @Id
    private String employeeId;
    private String employeeCode;
    private String employeeName;
    private LocalDate employeeDOB;
    private String employeeAge;
    private String employeeMarriedStatus;
    private String employeeGender;
    private String employeeEmail;
    private String employeeContact;
    private String employeeAddress;
    private String employeeCity;
    private String employeeState;
    private String employeePinCode;
    private String employeeCountry;
    private String employeeReligion;
    private String departmentId;
    private String designationId;
    private String employeeStatus;
    private String employeeCreatedDate;
    private String loginId;
}
