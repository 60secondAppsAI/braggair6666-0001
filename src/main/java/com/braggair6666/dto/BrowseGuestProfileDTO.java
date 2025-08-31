package com.braggair6666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseGuestProfileDTO {

	private Integer ownerId;

	private Integer guestProfileId;

	private Integer guestProfileStatus;
	
	private Integer nextOrPrevious;
}

