package com.braggair6666.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair6666.domain.Calendar;
import com.braggair6666.dto.CalendarDTO;
import com.braggair6666.dto.CalendarSearchDTO;
import com.braggair6666.dto.CalendarPageDTO;
import com.braggair6666.dto.CalendarConvertCriteriaDTO;
import com.braggair6666.service.GenericService;
import com.braggair6666.dto.common.RequestDTO;
import com.braggair6666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CalendarService extends GenericService<Calendar, Integer> {

	List<Calendar> findAll();

	ResultDTO addCalendar(CalendarDTO calendarDTO, RequestDTO requestDTO);

	ResultDTO updateCalendar(CalendarDTO calendarDTO, RequestDTO requestDTO);

    Page<Calendar> getAllCalendars(Pageable pageable);

    Page<Calendar> getAllCalendars(Specification<Calendar> spec, Pageable pageable);

	ResponseEntity<CalendarPageDTO> getCalendars(CalendarSearchDTO calendarSearchDTO);
	
	List<CalendarDTO> convertCalendarsToCalendarDTOs(List<Calendar> calendars, CalendarConvertCriteriaDTO convertCriteria);

	CalendarDTO getCalendarDTOById(Integer calendarId);



	
}
