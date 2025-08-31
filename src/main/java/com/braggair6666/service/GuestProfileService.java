package com.braggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair6666.domain.GuestProfile;
import com.braggair6666.dto.GuestProfileDTO;
import com.braggair6666.dto.GuestProfileSearchDTO;
import com.braggair6666.dto.GuestProfilePageDTO;
import com.braggair6666.dto.GuestProfileConvertCriteriaDTO;
import com.braggair6666.service.GenericService;
import com.braggair6666.dto.common.RequestDTO;
import com.braggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GuestProfileService extends GenericService<GuestProfile, Integer> {

	List<GuestProfile> findAll();

	ResultDTO addGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO);

	ResultDTO updateGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO);

    Page<GuestProfile> getAllGuestProfiles(Pageable pageable);

    Page<GuestProfile> getAllGuestProfiles(Specification<GuestProfile> spec, Pageable pageable);

	ResponseEntity<GuestProfilePageDTO> getGuestProfiles(GuestProfileSearchDTO guestProfileSearchDTO);
	
	List<GuestProfileDTO> convertGuestProfilesToGuestProfileDTOs(List<GuestProfile> guestProfiles, GuestProfileConvertCriteriaDTO convertCriteria);

	GuestProfileDTO getGuestProfileDTOById(Integer guestProfileId);



	
}
