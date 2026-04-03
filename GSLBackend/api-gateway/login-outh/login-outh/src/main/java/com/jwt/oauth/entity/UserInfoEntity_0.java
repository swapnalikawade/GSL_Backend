package com.jwt.oauth.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "USER_INFO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, name = "EMPLOYEE_CODE")
    private String employeeCode;

    @Column(nullable = false, name = "USER_NAME")
    private String userName;

    @Column(nullable = false, name = "DEPARTMENT_CODE")
    private String departmentCode;

    @Column(name = "USER_CREATED_BY")
    private String userCreatedBy;

    @Column(name = "USER_CREATED_DATE")
    private String userCreatedDate;

    @ElementCollection
    @CollectionTable(
        name = "USER_ACCESS",
        joinColumns = @JoinColumn(name = "USER_ID")
    )
    @Column(name = "ACCESS")
    private List<String> userAccess;

    @Column(nullable = false, name = "USER_ROLE")
    private String userRole;

    @Column(nullable = false, name = "PASSWORD")
    private String userPassword;

    @Column(nullable = false, name = "USER_STATUS")
    private String userStatus;

    @Column(name = "ALTERNATIVE_USER")
    private String alternativeUser;

    @Column(name = "USER_AVAILABLE")
    private Boolean userAvailable;

    @Column(name = "USER_LOCKING_REASON")
    private String userLockingReason;

    @Column(name = "USER_UNLOCKING_REASON")
    private String userUnlockingReason;

    @Column(name = "USER_LOCKING_UPDATED_DATE")
    private String userLockingUpdatedDate;

    @PrePersist
    public void prePersist() {
        this.userCreatedDate = LocalDate.now().toString();

        if (this.userAvailable == null) {
            this.userAvailable = true;
        }
    }
}