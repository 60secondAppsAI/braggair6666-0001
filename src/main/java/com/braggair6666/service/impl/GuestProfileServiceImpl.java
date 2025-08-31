package com.braggair6666.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.braggair6666.dao.GenericDAO;
import com.braggair6666.service.GenericService;
import com.braggair6666.service.impl.GenericServiceImpl;
import com.braggair6666.dao.GuestProfileDAO;
import com.braggair6666.domain.GuestProfile;
import com.braggair6666.dto.GuestProfileDTO;
import com.braggair6666.dto.GuestProfileSearchDTO;
import com.braggair6666.dto.GuestProfilePageDTO;
import com.braggair6666.dto.GuestProfileConvertCriteriaDTO;
import com.braggair6666.dto.common.RequestDTO;
import com.braggair6666.dto.common.ResultDTO;
import com.braggair6666.service.GuestProfileService;
import com.braggair6666.util.ControllerUtils;


@Service
public class GuestProfileServiceImpl extends GenericServiceImpl<GuestProfile, Integer> implements GuestProfileService {

    private final static Logger logger = LoggerFactory.getLogger(GuestProfileServiceImpl.class);

	@Autowired
	GuestProfileDAO guestProfileDao;

	

	@Override
	public GenericDAO<GuestProfile, Integer> getDAO() {
		return (GenericDAO<GuestProfile, Integer>) guestProfileDao;
	}
	
	public List<GuestProfile> findAll () {
		List<GuestProfile> guestProfiles = guestProfileDao.findAll();
		
		return guestProfiles;	
		
	}

	public ResultDTO addGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO) {

		GuestProfile guestProfile = new GuestProfile();

		guestProfile.setGuestProfileId(guestProfileDTO.getGuestProfileId());

		guestProfile.setDateOfBirth(guestProfileDTO.getDateOfBirth());

		guestProfile.setGovernmentId(guestProfileDTO.getGovernmentId());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		guestProfile = guestProfileDao.save(guestProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<GuestProfile> getAllGuestProfiles(Pageable pageable) {
		return guestProfileDao.findAll(pageable);
	}

	public Page<GuestProfile> getAllGuestProfiles(Specification<GuestProfile> spec, Pageable pageable) {
		return guestProfileDao.findAll(spec, pageable);
	}

	public ResponseEntity<GuestProfilePageDTO> getGuestProfiles(GuestProfileSearchDTO guestProfileSearchDTO) {
	
			Integer guestProfileId = guestProfileSearchDTO.getGuestProfileId(); 
 			Date dateOfBirth = guestProfileSearchDTO.getDateOfBirth();
 			String governmentId = guestProfileSearchDTO.getGovernmentId(); 
 			String sortBy = guestProfileSearchDTO.getSortBy();
			String sortOrder = guestProfileSearchDTO.getSortOrder();
			String searchQuery = guestProfileSearchDTO.getSearchQuery();
			Integer page = guestProfileSearchDTO.getPage();
			Integer size = guestProfileSearchDTO.getSize();

	        Specification<GuestProfile> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, guestProfileId, "guestProfileId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, dateOfBirth, "dateOfBirth");
			
			spec = ControllerUtils.andIfNecessary(spec, governmentId, "governmentId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("governmentId")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<GuestProfile> guestProfiles = this.getAllGuestProfiles(spec, pageable);
		
		//System.out.println(String.valueOf(guestProfiles.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(guestProfiles.getTotalPages()));
		
		List<GuestProfile> guestProfilesList = guestProfiles.getContent();
		
		GuestProfileConvertCriteriaDTO convertCriteria = new GuestProfileConvertCriteriaDTO();
		List<GuestProfileDTO> guestProfileDTOs = this.convertGuestProfilesToGuestProfileDTOs(guestProfilesList,convertCriteria);
		
		GuestProfilePageDTO guestProfilePageDTO = new GuestProfilePageDTO();
		guestProfilePageDTO.setGuestProfiles(guestProfileDTOs);
		guestProfilePageDTO.setTotalElements(guestProfiles.getTotalElements());
		return ResponseEntity.ok(guestProfilePageDTO);
	}

	public List<GuestProfileDTO> convertGuestProfilesToGuestProfileDTOs(List<GuestProfile> guestProfiles, GuestProfileConvertCriteriaDTO convertCriteria) {
		
		List<GuestProfileDTO> guestProfileDTOs = new ArrayList<GuestProfileDTO>();
		
		for (GuestProfile guestProfile : guestProfiles) {
			guestProfileDTOs.add(convertGuestProfileToGuestProfileDTO(guestProfile,convertCriteria));
		}
		
		return guestProfileDTOs;

	}
	
	public GuestProfileDTO convertGuestProfileToGuestProfileDTO(GuestProfile guestProfile, GuestProfileConvertCriteriaDTO convertCriteria) {
		
		GuestProfileDTO guestProfileDTO = new GuestProfileDTO();

		guestProfileDTO.setGuestProfileId(guestProfile.getGuestProfileId());

		guestProfileDTO.setDateOfBirth(guestProfile.getDateOfBirth());

		guestProfileDTO.setGovernmentId(guestProfile.getGovernmentId());
		
		return guestProfileDTO;
	}

	public ResultDTO updateGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO) {
		
		GuestProfile guestProfile = guestProfileDao.getById(guestProfileDTO.getGuestProfileId());
		
		guestProfile.setGuestProfileId(ControllerUtils.setValue(guestProfile.getGuestProfileId(), guestProfileDTO.getGuestProfileId()));
		
		guestProfile.setDateOfBirth(ControllerUtils.setValue(guestProfile.getDateOfBirth(), guestProfileDTO.getDateOfBirth()));
		
		guestProfile.setGovernmentId(ControllerUtils.setValue(guestProfile.getGovernmentId(), guestProfileDTO.getGovernmentId()));

        guestProfile = guestProfileDao.save(guestProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public GuestProfileDTO getGuestProfileDTOById(Integer guestProfileId) {
	
		GuestProfile guestProfile = guestProfileDao.getById(guestProfileId);
		
		GuestProfileConvertCriteriaDTO convertCriteria = new GuestProfileConvertCriteriaDTO();
		return(this.convertGuestProfileToGuestProfileDTO(guestProfile,convertCriteria));
	}

}
