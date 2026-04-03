/*
**************************************************************************************
* Program Name  : SaveLockingUnlockingResponse.java
* Author        : Kawade Swapnali
* Date          : 2026
* Purpose       : Response wrapper for saving user locking/unlocking history records.
**************************************************************************************
*/

package com.coder.locking.unlocking.model;

import java.util.List;

import lombok.Data;

@Data
public class SaveLockingUnlockingResponse {

    // ✔ Successfully saved history records (Lock/Unlock entries)
    private List<UserLocking> savedRecords;

    // ⚠ Duplicate / validation messages (optional use)
    private List<String> messages;
}