/*
**************************************************************************************
* Program Name  : CallLoggingController.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : REST Controller to handle Call Logging APIs (Save, Update, Fetch, Delete).
* Called From   : Frontend (Angular / UI)
* Beans Accessed: CallLoggingService
**************************************************************************************
*/
package com.coder.call_logging.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coder.call_logging.model.CallLogging;
import com.coder.call_logging.model.SaveToCallLoggingResponse;
import com.coder.call_logging.service.CallLoggingService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/call_logging_service")
public class CallLoggingController {

    @Autowired
    private final CallLoggingService callLoggingService;

    /* FETCH SINGLE CALL LOG BY CALL ID AND LOGIN ID EMP/2026/001 */ 
    @GetMapping("/single/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> getSingleCallLogging(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
    ) {
        try {
            String callId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;
            CallLogging callLogging = callLoggingService.getSingleCallLogging(callId, loginId);
            return new ResponseEntity<CallLogging>(callLogging, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/fetch-all-call-logging")
    public ResponseEntity<List<CallLogging>> fetchAllRecords(){
    	try {
    		List<CallLogging> result = callLoggingService.fetchAllCallLogging();
    		return new ResponseEntity<List<CallLogging>>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<CallLogging>>(HttpStatus.NOT_FOUND);
    	}
    }
    /* FETCH ALL CALL LOGS BY LOGIN ID */
    @GetMapping("/getAllCallLoggingByLoginId/{prefix}/{year}/{code}")
    public ResponseEntity<List<CallLogging>> getAllCallLoggingByLoginId(
    		@PathVariable String prefix,
    		@PathVariable String year,
    		@PathVariable String code
    		) {
    	try {
    		String loginId = prefix + "/" + year + "/" + code;
    		List<CallLogging> result = callLoggingService.getAllCallLoggingByLoginId(loginId);
    		return new ResponseEntity<List<CallLogging>>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<CallLogging>>(HttpStatus.NOT_FOUND);
    	}
    }

    @PostMapping("/saveAll")

    /* SAVE MULTIPLE CALL LOGS */
    public ResponseEntity<SaveToCallLoggingResponse> saveAllRecords(@RequestBody List<CallLogging> callLoggings) {
    	try {
    		SaveToCallLoggingResponse result = callLoggingService.saveAllCallLoggings(callLoggings);
    		return new ResponseEntity<SaveToCallLoggingResponse>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<SaveToCallLoggingResponse>(HttpStatus.NOT_FOUND);
    	}
    }

    /* UPDATE SINGLE CALL LOG */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> updateRecords(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @RequestBody CallLogging callLogging,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
    ) {
        try {
            String callId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 +"/"+ year1 +"/"+ code1;
            CallLogging updated = callLoggingService.update(callId, callLogging, loginId);
            return new ResponseEntity<CallLogging>(updated, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

   

    /* DELETE MULTIPLE CALL LOGS */
    @PostMapping("/delete-multipal-callLogging")
    public ResponseEntity<?> deleteMultipleRecords(@RequestBody List<String> callLoggingIds) {
    	try {
    		boolean result = callLoggingService.multipalDelete(callLoggingIds);
    		return new ResponseEntity<Boolean>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<Boolean>(HttpStatus.NOT_FOUND);
    	}
    }
}
