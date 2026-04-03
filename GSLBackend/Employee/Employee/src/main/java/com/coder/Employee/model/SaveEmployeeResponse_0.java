/*
**************************************************************************************
* Program Name  : SaveEmployeeResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : Response DTO for saving multiple Employee records.
*                 This class returns:
*                 - List of successfully saved Employee records
*                 - List of duplicate record messages which were skipped
*
* Table Used    : employee_info
**************************************************************************************
*/

package com.coder.Employee.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaveEmployeeResponse {

    /* List of successfully saved employees */
    private List<Employee> savedEmployees;

    /* Duplicate employee messages */
    private List<String> duplicateMessages;
}