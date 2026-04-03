package com.jwt.oauth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="USER_INFO")
public class UserInfoEntity {
    @Id
    @GeneratedValue
    private Long userId;

    @Column(nullable = false, name = "EMPLOYEE_CODE")
	private String employeeCode;
    
    @Column(nullable = false, name = "USER_NAME")
    private String userName;
    
    @Column(name = "DEPARTMENT_CODE")
    private String departmentCode;
    
	@Column(name = "USER_CREATED_BY")
	private String userCreatedBy;
	
	@Column(name = "USER_CREATED_DATE")
	private String userCreatedDate;
	
	@Column(name = "ACCESS")
	private List<String> userAccess;
	
	@Column(nullable = false, name = "USER_ROLE")
	private String userRole;
	
	@Column(nullable = false, name = "PASSWORD")
	private String userPassword;
	
	@Column(nullable = false, name = "USER_STATUS")
	private String userStatus;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<RefreshTokenEntity> refreshTokens;
}