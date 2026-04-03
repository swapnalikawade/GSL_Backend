/*
**************************************************************************************
* Program Name  : LockingUnlockingServiceImpl.java
* Author        : Kawade Swapnali
* Date          : 2026
* Purpose       : Service implementation for User Locking/Unlocking (History आधारित).
**************************************************************************************
*/

package com.coder.locking.unlocking.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coder.locking.unlocking.model.UserLocking;
import com.coder.locking.unlocking.model.SaveLockingUnlockingResponse;
import com.coder.locking.unlocking.repository.LockingUnlockingRepository;
import com.coder.locking.unlocking.service.LockingUnlockingService;

@Service
public class LockingUnlockingServiceImpl implements LockingUnlockingService {

    @Autowired
    private LockingUnlockingRepository repository;

    // 🔹 FETCH ALL
    @Override
    public List<UserLocking> fetchAllUserLocking() {
        return repository.findAll();
    }

    // 🔹 FETCH BY USER ID (history)
    @Override
    public List<UserLocking> getByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    // 🔹 FETCH BY EMPLOYEE CODE
    @Override
    public List<UserLocking> getByEmployeeCode(String employeeCode) {
        return repository.findByEmployeeCode(employeeCode);
    }

    // 🔥 SAVE MULTIPLE (history insert)
    @Override
    public SaveLockingUnlockingResponse saveAll(List<UserLocking> list) {

        List<UserLocking> savedRecords = new ArrayList<>();
        List<String> messages = new ArrayList<>();

        for (UserLocking u : list) {

            // 🔥 ALWAYS NEW ENTRY (no duplicate check)
            UserLocking saved = repository.save(u);

            savedRecords.add(saved);
            messages.add("User " + u.getEmployeeCode() + " status saved as " + u.getUserStatus());
        }

        SaveLockingUnlockingResponse response = new SaveLockingUnlockingResponse();
        response.setSavedRecords(savedRecords);
        response.setMessages(messages);

        return response;
    }

    // 🔥 TOGGLE LOCK / UNLOCK (MOST IMPORTANT)
    @Override
    public UserLocking toggleLockUnlock(UserLocking request) {

        // 🔍 Get latest status
        UserLocking latest = repository.findTopByUserIdOrderByIdDesc(request.getUserId());

        String newStatus = "Locked";

        if (latest != null && "Locked".equalsIgnoreCase(latest.getUserStatus())) {
            newStatus = "Unlocked";
        }

        // 🔥 CREATE NEW ENTRY (history)
        UserLocking newEntry = new UserLocking();
        newEntry.setUserId(request.getUserId());
        newEntry.setEmployeeCode(request.getEmployeeCode());
        newEntry.setUserName(request.getUserName());
        newEntry.setUserAccess(request.getUserAccess());
        newEntry.setUserRole(request.getUserRole());
        newEntry.setUserCreatedBy(request.getUserCreatedBy());
        newEntry.setUserCreatedDate(request.getUserCreatedDate());

        newEntry.setUserStatus(newStatus);
        newEntry.setReason(request.getReason());
        newEntry.setUpdatedDate(request.getUpdatedDate());

        return repository.save(newEntry);
    }

    // 🔹 DELETE MULTIPLE
    @Override
    public boolean deleteMultiple(List<Long> ids) {
        repository.deleteAllById(ids);
        return true;
    }

    // 🔹 IMPORT (basic version)
    @Override
    public List<UserLocking> importFromExcel(org.springframework.web.multipart.MultipartFile file) throws Exception {
        // 👉 तू designation सारखाच logic वापरू शकतोस
        return new ArrayList<>();
    }
}