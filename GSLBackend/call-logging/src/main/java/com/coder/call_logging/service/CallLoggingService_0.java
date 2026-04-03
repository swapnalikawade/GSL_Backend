/*
**************************************************************************************
* Program Name  : CallLoggingService.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Service interface for Call Logging business logic.
* Called From   : CallLoggingController
* Beans Accessed: CallLogging, SaveToCallLoggingResponse
**************************************************************************************
*/
package com.coder.call_logging.service;

import java.util.List;

import com.coder.call_logging.model.CallLogging;
import com.coder.call_logging.model.SaveToCallLoggingResponse;

public interface CallLoggingService {

    /* FETCH SINGLE CALL LOG BY CALL ID AND LOGIN ID */
    CallLogging getSingleCallLogging(String callLoggingId, String loginId);
    /* FETCH ALL CALLLoGING */
	List<CallLogging> fetchAllCallLogging();

    /* FETCH ALL CALL LOGS BY LOGIN ID */
    List<CallLogging> getAllCallLoggingByLoginId(String loginId);

    /*
     * SAVE MULTIPLE CALL LOGS AT ONE TIME
     * Example: CALL/2026/001
     */
    SaveToCallLoggingResponse saveAllCallLoggings(List<CallLogging> callLoggings);

    /* UPDATE SINGLE CALL LOG */
    CallLogging update(String callLoggingId, CallLogging callLogging, String loginId);

   

    /* DELETE MULTIPLE CALL LOGS */
    boolean multipalDelete(List<String> callLoggingIds);
}
