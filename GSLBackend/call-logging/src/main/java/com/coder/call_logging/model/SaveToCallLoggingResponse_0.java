/*
**************************************************************************************
* Program Name  : SaveToCallLoggingResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Response wrapper class for Call Logging save operations.
* Called From   : CallLoggingServiceImpl
* Beans Accessed: CallLogging
**************************************************************************************
*/
package com.coder.call_logging.model;

import java.util.List;

import lombok.Data;

@Data

public class SaveToCallLoggingResponse {

    private List<CallLogging> saveCallLoggings;

    private List<String> duplicateMessages;
}
