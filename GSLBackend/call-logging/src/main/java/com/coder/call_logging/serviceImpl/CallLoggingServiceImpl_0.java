/*
**************************************************************************************
* Program Name  : CallLoggingServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Implements business logic for Call Logging module.
* Called From   : CallLoggingController
* Beans Accessed: CallLoggingRepository, CallLogging
**************************************************************************************
*/
package com.coder.call_logging.serviceImpl;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.call_logging.model.CallLogging;
import com.coder.call_logging.model.SaveToCallLoggingResponse;
import com.coder.call_logging.repository.CallLoggingRepository;
import com.coder.call_logging.service.CallLoggingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CallLoggingServiceImpl implements CallLoggingService {

    @Autowired
    private final CallLoggingRepository callLoggingRepository;

    /* FETCH SINGLE CALL LOG BY CALL ID AND LOGIN ID */
    @Override
    public CallLogging getSingleCallLogging(String callId, String loginId) {
        return callLoggingRepository.findByCallLogIdAndLoginId(callId, loginId)
                .orElseThrow(() -> new NoSuchElementException("Call log record does not exist!"));
    }

    /* FETCH ALL CALL LOGS BY LOGIN ID */
    @Override
    public List<CallLogging> getAllCallLoggingByLoginId(String loginId) {
        return callLoggingRepository.findAllByLoginId(loginId);
    }

    /* FETCH ALL DESIGNATION */
	@Override
	public List<CallLogging> fetchAllCallLogging(){
		return callLoggingRepository.findAll();
	}
    /* SAVE MULTIPLE CALL LOGS + AUTO ID (CALL/2026/001) */
    @Override
    public SaveToCallLoggingResponse saveAllCallLoggings(List<CallLogging> callLoggings) {

        String prefix = "CALL";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<CallLogging> saveToCallLoggings = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                callLoggingRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);
            String[] parts = latestId.split("/");
            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (CallLogging c : callLoggings) {

            Optional<CallLogging> exists =
                    callLoggingRepository.checkDuplicateRecords(
                            c.getAssetId(),
                            c.getCallDateTime(),
                            c.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add("Duplicate call already exists for asset: " + c.getAssetId());
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            c.setCallLogId(idPrefix + formattedNumber);   // ✅ Correct ID field
            saveToCallLoggings.add(c);
        }

        List<CallLogging> saved = callLoggingRepository.saveAll(saveToCallLoggings);

        SaveToCallLoggingResponse response = new SaveToCallLoggingResponse();
        response.setSaveCallLoggings(saved);
        response.setDuplicateMessages(duplicateMessages);
        return response;
    }

    /* UPDATE SINGLE CALL LOG (ALL FIELDS) */
    @Override
    public CallLogging update(String callId, CallLogging callLogging, String loginId) {

        CallLogging callLoggingdb = callLoggingRepository.findByCallLogIdAndLoginId(callId, loginId)
                .orElseThrow(() -> new NoSuchElementException("Call log record does not exist!"));

        callLoggingdb.setDepartmentId(callLogging.getDepartmentId());
        callLoggingdb.setEmployeeId(callLogging.getEmployeeId());
        callLoggingdb.setEmployeeName(callLogging.getEmployeeName());

        callLoggingdb.setContactNumber(callLogging.getContactNumber());
        callLoggingdb.setEmailAddress(callLogging.getEmailAddress());

        callLoggingdb.setLocation(callLogging.getLocation());

        callLoggingdb.setAssetId(callLogging.getAssetId());
        callLoggingdb.setAssetName(callLogging.getAssetName());

        callLoggingdb.setProblemType(callLogging.getProblemType());

        callLoggingdb.setProblemDescription(callLogging.getProblemDescription());
        callLoggingdb.setCallPriority(callLogging.getCallPriority());
        callLoggingdb.setCallStatus(callLogging.getCallStatus());
        callLoggingdb.setAssignedTechnician(callLogging.getAssignedTechnician());
        
        callLoggingdb.setCallDateTime(callLogging.getCallDateTime());
        callLoggingdb.setRemarks(callLogging.getRemarks());
        callLoggingdb.setCloseDate(callLogging.getCloseDate());
        
        callLoggingdb.setLoginId(loginId);

        return callLoggingRepository.saveAndFlush(callLoggingdb);
    }

  

    /* DELETE MULTIPLE CALL LOGS */
    @Override
    public boolean multipalDelete(List<String> callLoggingIds) {
        callLoggingRepository.deleteAllById(callLoggingIds);
        return true;
    }
}
