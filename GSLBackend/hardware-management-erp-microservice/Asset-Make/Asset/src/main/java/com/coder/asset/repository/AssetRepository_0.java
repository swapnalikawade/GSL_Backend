/*
**************************************************************************************
* Program Name  : AssetRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Master module.
*
* Description   : This repository provides JPA methods to fetch single asset,
*                 fetch all assets login-wise, auto-generate Asset ID,
*                 and check duplicate asset records.
*
* Functions     : findByAssetIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetServiceImpl
* Beans Accessed: Asset (Entity), asset_info (Table)
**************************************************************************************
*/

package com.coder.asset.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.coder.asset.model.Asset;
@Repository
public interface AssetRepository extends JpaRepository<Asset, String>{

	/*
	 * FETCH THE SINGAL Asset BY Asset ID AND Login ID
	 */
	Optional<Asset> findByAssetIdAndLoginId(String assetId, String loginId);
	/* FIND THE MAX Asset ID FOR CREATE A NEW Asset ID */ 
	@Query("SELECT d.assetId FROM Asset d " +
		       "WHERE d.assetId LIKE CONCAT(:prefix,'%') " +
		       "ORDER BY d.assetId DESC")
		List<String> findTopByPrefix(
		        @org.springframework.data.repository.query.Param("prefix") String prefix,
		        Pageable pageable
		);

	/* FIND THE ALL Asset Login Wise RECORDS */
	 List<Asset> findAllByLoginId(String loginId);
	/*CHECK THE DUPLICATE ENTRY*/
	    @Query("SELECT a FROM Asset a WHERE a.assetName = :assetName AND a.assetCreatedDate = :assetCreatedDate AND a.loginId = :loginId")

	Optional<Asset> checkDuplicateRecords(String assetName,LocalDate assetCreatedDate,String loginId);
	}
