/*
**************************************************************************************
* Program Name  : LockingUnlockingRepository.java
* Author        : Kawade Swapnali
* Date          : 2026
* Purpose       : To perform DB operations for User Locking/Unlocking (History आधारित).
**************************************************************************************
*/

package com.coder.locking.unlocking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.coder.locking.unlocking.model.UserLocking;

@Repository
public interface LockingUnlockingRepository extends JpaRepository<UserLocking, Long> {

    // 🔥 FIND ALL HISTORY OF PARTICULAR USER
    List<UserLocking> findByUserId(Long userId);

    // 🔥 FIND ALL RECORDS BY EMPLOYEE CODE
    List<UserLocking> findByEmployeeCode(String employeeCode);

    // 🔥 FIND LATEST STATUS (optional use)
    UserLocking findTopByUserIdOrderByIdDesc(Long userId);

    // 🔥 FIND ALL LOCKED USERS
    List<UserLocking> findByUserStatus(String userStatus);

}