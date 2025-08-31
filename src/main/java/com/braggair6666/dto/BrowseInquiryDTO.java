package com.braggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseInquiryDTO {

	private Integer ownerId;

	private Integer inquiryId;

	private Integer inquiryStatus;
	
	private Integer nextOrPrevious;
}

