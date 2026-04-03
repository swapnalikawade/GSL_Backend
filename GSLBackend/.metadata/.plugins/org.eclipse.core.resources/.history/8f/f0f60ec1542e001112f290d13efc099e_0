/*
**************************************************************************************
* Program Name  : LockingUnlockingController.java
* Author        : Kawade Swapnali
* Date          : 2026
* Purpose       : REST Controller for User Locking/Unlocking module.
* Called From   : Frontend (Angular)
* Beans Accessed: LockingUnlockingService
**************************************************************************************
*/

package com.coder.locking.unlocking.controller;

import java.util.List;
import java.util.NoSuchElementException;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coder.locking.unlocking.model.UserLocking;
import com.coder.locking.unlocking.model.SaveLockingUnlockingResponse;
import com.coder.locking.unlocking.service.LockingUnlockingService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/locking_unlocking_service")
public class LockingUnlockingController {

    @Autowired
    private final LockingUnlockingService service;

    // 🔹 FETCH ALL HISTORY
    @GetMapping("/fetch-all")
    public ResponseEntity<List<UserLocking>> fetchAll() {
        try {
            List<UserLocking> result = service.fetchAllUserLocking();
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 🔹 FETCH BY USER ID
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<UserLocking>> getByUserId(@PathVariable Long userId) {
        List<UserLocking> result = service.getByUserId(userId);
        return ResponseEntity.ok(result);
    }

    // 🔹 FETCH BY EMPLOYEE CODE
    @GetMapping("/by-emp/{employeeCode}")
    public ResponseEntity<List<UserLocking>> getByEmployeeCode(@PathVariable String employeeCode) {
        List<UserLocking> result = service.getByEmployeeCode(employeeCode);
        return ResponseEntity.ok(result);
    }

    // 🔥 SAVE MULTIPLE (LOCK / UNLOCK HISTORY)
    @PostMapping("/saveAll")
    public ResponseEntity<SaveLockingUnlockingResponse> saveAll(
            @RequestBody List<UserLocking> list) {

        SaveLockingUnlockingResponse result = service.saveAll(list);
        return ResponseEntity.ok(result);
    }

    // 🔥 TOGGLE LOCK / UNLOCK (MOST IMPORTANT)
    @PostMapping("/toggle")
    public ResponseEntity<UserLocking> toggleStatus(
            @RequestBody UserLocking request) {

        UserLocking result = service.toggleLockUnlock(request);
        return ResponseEntity.ok(result);
    }

    // 🔹 DELETE MULTIPLE
    @PostMapping("/delete")
    public ResponseEntity<Boolean> deleteMultiple(
            @RequestBody List<Long> ids) {

        boolean result = service.deleteMultiple(ids);
        return ResponseEntity.ok(result);
    }
}