package com.coder.department.serviceImpl;
import java.io.InputStream;
import java.time.Year;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;


import com.coder.department.model.DepartmentEntity;
import com.coder.department.model.SaveDepartmentResponse;
import com.coder.department.repository.DepartmentRepository;
import com.coder.department.service.DepartmentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	/* FETCH THE SINGAL DEPARTMENT BY DEPARTMENT ID AND COMPANY ID */
	@Override
	public DepartmentEntity getSingalDepartment(String departmentId) {
		Optional<DepartmentEntity> departmentOp = departmentRepository.findById(departmentId);
		if(departmentOp.isEmpty()) {
			throw new RuntimeException("Department Not Exist !");
		}
		else {
			
			/*
			 * DepartmentEntity department = departmentOp.get();
			 * 
			 * Employee[] forObject = restTemplate.getForObject(
			 * "http://localhost:8310/employee_service/all/department/"+department.
			 * getDepartmentId(),Employee[].class); log.info("{}: "+ forObject);
			 * 
			 * List<Employee> listEmployee = Arrays.stream(forObject).toList();
			 * 
			 * List<Employee> designationList = listEmployee.stream().map(employee -> {
			 * ResponseEntity<Designation> forEntity =
			 * restTemplate.getForEntity("http://localhost:8304/designation_service/single/"
			 * +employee.getEmployeeDesignation(),Designation.class); Designation
			 * designation = forEntity.getBody(); log.info("response status code:  {}"+
			 * forEntity.getStatusCode());
			 * 
			 * employee.setDesignation(designation);
			 * 
			 * return employee; }).collect(Collectors.toList());
			 * 
			 * department.setEmployee(designationList);
			 * 
			 * return department;
			 */
			
			return departmentOp.get();
		}
	}
	
	/* FETCH ALL DEPARTMENT */
	@Override
	public List<DepartmentEntity> fetchAllDepartment(){
		return departmentRepository.findAll();
	}
	
	/*
	 * UPDATE SINGAL DEPARTMENT DEPARTMENT ID AND COMPANY ID
	 */
	@Override
	public DepartmentEntity update(String departmentId, DepartmentEntity departmentEntity) {
		Optional<DepartmentEntity> departmentOp = departmentRepository.findById(departmentId);
		if(departmentOp.isEmpty()) {
			throw new RuntimeException("This Department Records Not Exist !");
		}
		else {
			DepartmentEntity departmentDb = departmentOp.get();
			departmentDb.setDepartmentName(departmentEntity.getDepartmentName());
			departmentDb.setDepartmentPhone(departmentEntity.getDepartmentPhone());
			departmentDb.setDepartmentCreateDate(departmentEntity.getDepartmentCreateDate());
			departmentDb.setDepartmentCurrentEmployee(departmentEntity.getDepartmentCurrentEmployee());
			departmentDb.setLoginId(departmentEntity.getLoginId());
			departmentDb.setStatus(departmentEntity.getStatus());
			return departmentRepository.saveAndFlush(departmentDb);
		}
	}

	/*
	 * FETCH ALL DEPARTMENT RECORDS BY COMPANY ID
	 */
	@Override
	public List<DepartmentEntity> fetchAllDepartmentByCompany(String headCompanyId) {
		List<DepartmentEntity> result = departmentRepository.findAllByLoginId(headCompanyId);
		return result;
	}

	/*
	 * SAVE THE MULTIPAL RECORDS AT ONE TIME AND AUTOMATICALLY GENERATE THE DEPARTMENT ID
	 * BY DEP, YEARS AND CODE FOR EXAMPLE DEP/2026/001
	 */
	@Override
	public SaveDepartmentResponse saveAllDepartment(List<DepartmentEntity> department) {
	    String prefix = "DEP";
	    int currentYear = Year.now().getValue(); // DEP/2026/001
	    String idPrefix = prefix + "/" + currentYear + "/"; // DEP/2026/
	    List<DepartmentEntity> saveToDepartment = new ArrayList<>();
	    List<String> dublicateMessages = new ArrayList<>();

	    List<String> existingIds = departmentRepository.findTopByPrefix(idPrefix);
	    int nextNumber = 1;

	    if (!existingIds.isEmpty()) {
	        String latestId = existingIds.get(0);
	        String[] parts = latestId.split("/");
	        if (parts.length == 3) {
	            try {
	                nextNumber = Integer.parseInt(parts[2]) + 1;
	            } catch (NumberFormatException e) {
	                nextNumber = 1;
	            }
	        }
	    }

	    for (DepartmentEntity d : department) {
	    	
	    	Optional<DepartmentEntity> exists = departmentRepository.findByDepartmentName(d.getDepartmentName());
	    	if(exists.isPresent()) {
	    		dublicateMessages.add("Already Create this Department: "+ d.getDepartmentName());
	    		continue;
	    	}
	    	
	        String formattedNumber = String.format("%03d", nextNumber++);
	        d.setDepartmentId(idPrefix + formattedNumber);
	        saveToDepartment.add(d);
	    }

	    List<DepartmentEntity> saved = departmentRepository.saveAll(saveToDepartment);
	    SaveDepartmentResponse response = new SaveDepartmentResponse();
	    response.setSaveDepartment(saved);
	    response.setDublicateMessages(dublicateMessages);
	    return response;
	}

	/*
	 * MULTIPAL RECORDS DELETE AT ONE TIME BY DEPARTMENTID LIST
	 */
	@Override
	public boolean deleteMultipleDepartments(List<String> departmentId) {
		departmentRepository.deleteAllById(departmentId);
		return true;
	}
	
    @Transactional
    /* IMPORT THE EMPLOYEE BY USING EXCEL FILE */
    public List<DepartmentEntity> importFromExcel(MultipartFile file) throws Exception {
        List<DepartmentEntity> saved = new ArrayList<>();
        List<String> dublicateMessages = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            if (sheet == null) return saved;

            Iterator<Row> rowIt = sheet.iterator();
            if (!rowIt.hasNext()) return saved;

            // ✅ Handle null safely
            Row header = rowIt.next();
            Map<String, Integer> colIndex = new HashMap<>();
            for (Cell cell : header) {
                String h = Optional.ofNullable(getCellString(cell))
                        .map(String::trim)
                        .map(String::toLowerCase)
                        .orElse("");
                if (!h.isEmpty()) {
                    colIndex.put(h, cell.getColumnIndex());
                }
            }

            String year = String.valueOf(Year.now().getValue());
            String prefix = "DEP/" + year + "/%";
            String maxId = departmentRepository.findMaxDepartmentIdByPrefix(prefix);
            int seqStart = 0;

            if (maxId != null && !maxId.isBlank()) {
                String[] parts = maxId.split("/");
                try {
                    seqStart = Integer.parseInt(parts[parts.length - 1]);
                } catch (NumberFormatException ignored) {}
            }

            while (rowIt.hasNext()) {
                Row r = rowIt.next();
                if (isRowEmpty(r)) continue;

//                String departmentId = getCellValueByHeader(r, colIndex, "id");
                String departmentName = getCellValueByHeader(r, colIndex, "Department Name");
                String departmentPhone = getCellValueByHeader(r, colIndex, "Department Phone");
                String departmentCreatedDate = getCellValueByHeader(r, colIndex, "Created Date");
                if (departmentCreatedDate == null) {
                	departmentCreatedDate = getCellValueByHeader(r, colIndex, "departmentCreatedDate");
                }
                String departmentCurrentEmployee = getCellValueByHeader(r, colIndex, "Current Employee");
                String loginId = getCellValueByHeader(r, colIndex, "Login Id");
                String status = getCellValueByHeader(r, colIndex, "Status");

                if ((departmentName == null || departmentName.isBlank())) continue;

                seqStart++;
                String newDepId = String.format("DEP/%s/%03d", year, seqStart);

                DepartmentEntity e = new DepartmentEntity();
                e.setDepartmentId(newDepId);
                e.setDepartmentName(departmentName);
                e.setDepartmentPhone(departmentPhone);
                e.setDepartmentCreateDate(departmentCreatedDate);
                e.setDepartmentCurrentEmployee(departmentCurrentEmployee);
                e.setLoginId(loginId);
                e.setStatus(status);

                saved.add(departmentRepository.save(e));
            }
        }
        return saved;
    }

    private static String getCellValueByHeader(Row row, Map<String, Integer> map, String headerName) {
        Integer idx = map.get(headerName.toLowerCase());
        if (idx == null) return null;
        return getCellString(row.getCell(idx));
    }

    private static String getCellString(Cell cell) {
        if (cell == null) return null;
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue().toLocalDate().toString();
                } else {
                    double d = cell.getNumericCellValue();
                    return (d == Math.floor(d)) ? String.valueOf((long) d) : String.valueOf(d);
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue();
                } catch (Exception ex) {
                    return String.valueOf(cell.getNumericCellValue());
                }
            default:
                return null;
        }
    }

    private static boolean isRowEmpty(Row row) {
        for (Cell c : row) {
            String s = getCellString(c);
            if (s != null && !s.trim().isEmpty()) return false;
        }
        return true;
    }
}
