package com.coder.department.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "department_info")
public class DepartmentEntity{
	@Id
	private String departmentId;
	private String departmentName;
	private String departmentPhone;
	private String departmentCreateDate;
	private String departmentCurrentEmployee;
	private String loginId;
	private String status;
	
}
