package com.braggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHostProfileDTO {

	private Integer ownerId;

	private Integer hostProfileId;

	private Integer hostProfileStatus;
	
	private Integer nextOrPrevious;
}

