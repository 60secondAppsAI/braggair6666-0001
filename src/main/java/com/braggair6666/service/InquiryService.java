package com.braggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair6666.domain.Inquiry;
import com.braggair6666.dto.InquiryDTO;
import com.braggair6666.dto.InquirySearchDTO;
import com.braggair6666.dto.InquiryPageDTO;
import com.braggair6666.dto.InquiryConvertCriteriaDTO;
import com.braggair6666.service.GenericService;
import com.braggair6666.dto.common.RequestDTO;
import com.braggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InquiryService extends GenericService<Inquiry, Integer> {

	List<Inquiry> findAll();

	ResultDTO addInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO);

	ResultDTO updateInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO);

    Page<Inquiry> getAllInquirys(Pageable pageable);

    Page<Inquiry> getAllInquirys(Specification<Inquiry> spec, Pageable pageable);

	ResponseEntity<InquiryPageDTO> getInquirys(InquirySearchDTO inquirySearchDTO);
	
	List<InquiryDTO> convertInquirysToInquiryDTOs(List<Inquiry> inquirys, InquiryConvertCriteriaDTO convertCriteria);

	InquiryDTO getInquiryDTOById(Integer inquiryId);



	
}
