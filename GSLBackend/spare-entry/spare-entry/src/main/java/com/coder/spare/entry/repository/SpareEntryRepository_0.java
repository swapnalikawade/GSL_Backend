/*
**************************************************************************************
* Program Name  : SpareEntryRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 16, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : To perform database operations for Spare Entry module such as
*                 Fetch, Auto-Id support, and Duplicate validation.
*
* 
*
* Functions     : findBySpareEntryIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : SpareEntryServiceImpl
* Beans Accessed: SpareEntry (Entity), spare_entry (Table)
**************************************************************************************
*/
package com.coder.spare.entry.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.spare.entry.model.SpareEntry;
@Repository
public interface SpareEntryRepository extends JpaRepository<SpareEntry, String> {

    Optional<SpareEntry> findBySpareEntryIdAndLoginId(String spareEntryId, String loginId);

    @Query("""
        SELECT s.spareEntryId
        FROM SpareEntry s
        WHERE s.spareEntryId LIKE CONCAT(:prefix, '%')
        ORDER BY s.spareEntryId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    List<SpareEntry> findAllByLoginId(String loginId);

    @Query("""
        SELECT s FROM SpareEntry s
        WHERE s.spareEntryassetId = :assetId
        AND s.spareEntryName = :spareName
        AND s.spareEntryDate = :entryDate
        AND s.loginId = :loginId
    """)
    Optional<SpareEntry> checkDuplicateRecords(
            @Param("assetId") String assetId,
            @Param("spareName") String spareName,
            @Param("entryDate") LocalDate entryDate,
            @Param("loginId") String loginId
    );
}