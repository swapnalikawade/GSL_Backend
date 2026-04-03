/*
**************************************************************************************
* Program Name  : CallLogging.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To store Call Logging details raised by users for asset/service issues.
* Called From   : CallLoggingController
* Beans Accessed: NA (Entity Class)
**************************************************************************************
*/
package com.coder.call_logging.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "call_logging_info")
public class CallLogging {

    @Id
    private String callLogId;
    private String departmentId;
    @Column(name = "employee_id")
    private String employeeId;

    @Column(name = "employee_name")
    private String employeeName;

    @Column(name = "contact_number")
    private String contactNumber;
    private String emailAddress;
    private String location;
    private String assetId;
    private String assetName;
    private String problemType;
    private String problemDescription;  
    private String callPriority;
    private String callStatus;
    private String assignedTechnician;
    private String callDateTime;
    private String remarks;
    private LocalDate closeDate;
    private String loginId;
    
}
