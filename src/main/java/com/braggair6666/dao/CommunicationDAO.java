package com.braggair6666.dao;

import java.util.List;
import java.util.Date;

import com.braggair6666.dao.GenericDAO;
import com.braggair6666.domain.Communication;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CommunicationDAO extends GenericDAO<Communication, Integer> {
  
	List<Communication> findAll();
	


}

