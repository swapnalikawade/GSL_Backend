/*
**************************************************************************************
* Program Name  : LockingUnlockingService.java
* Author        : Kawade Swapnali
* Date          : 2026
* Purpose       : Service interface for User Locking/Unlocking (History based).
**************************************************************************************
*/

package com.coder.locking.unlocking.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.coder.locking.unlocking.model.UserLocking;
import com.coder.locking.unlocking.model.SaveLockingUnlockingResponse;

public interface LockingUnlockingService {

    /* 🔹 FETCH ALL LOCKING/UNLOCKING HISTORY */
    List<UserLocking> fetchAllUserLocking();

    /* 🔹 FETCH HISTORY BY USER ID */
    List<UserLocking> getByUserId(Long userId);

    /* 🔹 FETCH HISTORY BY EMPLOYEE CODE */
    List<UserLocking> getByEmployeeCode(String employeeCode);

    /*
     * 🔥 SAVE MULTIPLE LOCK/UNLOCK RECORDS
     * 👉 Each action will create NEW ENTRY (history maintained)
     */
    SaveLockingUnlockingResponse saveAll(List<UserLocking> userLockingList);

    /*
     * 🔥 LOCK / UNLOCK SINGLE USER
     * 👉 This will NOT update → will INSERT new record
     */
    UserLocking toggleLockUnlock(UserLocking userLocking);

    /* 🔹 DELETE MULTIPLE RECORDS (history delete optional) */
    boolean deleteMultiple(List<Long> ids);

    /* 🔹 IMPORT DATA FROM EXCEL */
    List<UserLocking> importFromExcel(MultipartFile file) throws Exception;

}