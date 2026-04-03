package com.coder.department.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class SaveDepartmentResponse {
	private List<DepartmentEntity> saveDepartment;
	private List<String> dublicateMessages;
}
