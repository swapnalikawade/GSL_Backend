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
@Table(name = "USER_INFO")
public class UserInfoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    // ✅ ACCESS LIST
    @ElementCollection
    @CollectionTable(name = "USER_ACCESS", joinColumns = @JoinColumn(name = "USER_ID"))
    @Column(name = "ACCESS")
    private List<String> userAccess;

    @Column(nullable = false, name = "USER_ROLE")
    private String userRole;

    @Column(nullable = false, name = "PASSWORD")
    private String userPassword;

    @Column(nullable = false, name = "USER_STATUS")
    private String userStatus;

    // 🔥 LOCKING FIELD
    @Column(name = "ALTERNATIVE_USER")
    private String alternativeUser;

    // ✅ NEW FIELD (IMPORTANT 🔥)
    @Column(name = "REASON")
    private String reason;   // nullable (no restriction)

    // 🔁 REFRESH TOKEN
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<RefreshTokenEntity> refreshTokens;
}