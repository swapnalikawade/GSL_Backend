/*
**************************************************************************************
* Program Name  : SaveDesignationResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : Response wrapper for saving multiple Designation records.
**************************************************************************************
*/
package com.coder.designation.model;

import java.util.List;

import lombok.Data;

@Data
public class SaveDesignationResponse {
	private List<Designation> saveDesignation;
	private List<String> dublicateMessages;
}
