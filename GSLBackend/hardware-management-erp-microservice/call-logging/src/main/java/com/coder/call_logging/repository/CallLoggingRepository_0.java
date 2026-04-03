/*
**************************************************************************************
* Program Name  : CallLoggingRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Call Logging module.
* Called From   : CallLoggingServiceImpl
* Beans Accessed: CallLogging (Entity)
**************************************************************************************
*/
package com.coder.call_logging.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import com.coder.call_logging.model.CallLogging;

@Repository
public interface CallLoggingRepository extends JpaRepository<CallLogging, String> {

    /* FETCH SINGLE CALL LOG BY CALL ID AND LOGIN ID */
	Optional<CallLogging> findByCallLogIdAndLoginId(String callLogId, String loginId);
	
    /* FIND LAST CALL ID FOR AUTO GENERATION (CALL/2026/001) */
    @Query("""
        SELECT c.callLogId
        FROM CallLogging c
        WHERE c.callLogId LIKE CONCAT(:prefix, '%')
        ORDER BY c.callLogId DESC
    """)
    List<String> findTopByPrefix(@Param("prefix") String prefix, Pageable pageable);
    /* FIND THE MAX DESIGNATION ID FOR CREATE A NEW DESIGNATION ID AFTER DATA IMPORT TIME */ 
  	@Query(value = "SELECT callLogId FROM call_logging_info WHERE callLogId LIKE :prefix ORDER BY callLogId DESC LIMIT 1", nativeQuery = true)
      String findMaxCallLoggingIdByPrefix(@Param("prefix") String prefix);

    /* FETCH ALL CALL LOGS BY LOGIN ID */
    List<CallLogging> findAllByLoginId(String loginId);

    /* CHECK DUPLICATE CALL (assetId + callDate + loginId) */
    @Query("""
            SELECT c FROM CallLogging c
            WHERE c.assetId = :assetId
            AND c.callDateTime = :callDateTime
            AND c.loginId = :loginId
            """)
    Optional<CallLogging> checkDuplicateRecords(
            @Param("assetId") String assetId,
            @Param("callDateTime") String callDateTime,
            @Param("loginId") String loginId
    );

}
