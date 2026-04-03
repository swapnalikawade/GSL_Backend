/*
**************************************************************************************
* Program Name  : UserLocking.java
* Author        : Kawade Swapnali
* Date          : 2026
* Purpose       : Entity model for User Locking/Unlocking with history tracking.
*
* Table Name    : user_locking_info
**************************************************************************************
*/

package com.coder.locking.unlocking.model;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user_locking_info")
public class UserLocking {

    // 🔥 NEW PRIMARY KEY (Auto Increment)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔹 ORIGINAL USER ID (duplicate allowed)
    private Long userId;

    // 🔹 USER DETAILS
    private String employeeCode;
    private String userName;

    private String userCreatedBy;
    private String userCreatedDate;

    // 🔥 userAccess list
    @ElementCollection
    @CollectionTable(name = "user_access_list", joinColumns = @JoinColumn(name = "locking_id"))
    @Column(name = "access")
    private List<String> userAccess;

    private String userRole;

    // 🔒 Locked / 🔓 Unlocked
    private String userStatus;

    // 🔥 Common reason
    private String reason;

    private String updatedDate;
}