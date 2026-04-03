/*
**************************************************************************************
* Program Name  : Designation.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : Entity model for Designation master.
*                 Used to store designation details like code, name, status.
*
* Table Name    : designation_info
**************************************************************************************
*/

package com.coder.designation.model;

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
@Table(name = "designation_info")
public class Designation {
   @Id
   private String designationId;
   private String designationCode;
   private String designationName;
   private String createdDate;
   private String loginId;
   private String status;
}