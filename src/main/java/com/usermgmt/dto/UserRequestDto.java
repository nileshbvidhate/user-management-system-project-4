package com.usermgmt.dto;

import java.time.LocalDate;
import com.usermgmt.enums.Gender;

import lombok.Data;

@Data
public class UserRequestDto {
	  	private String name;
	    private String email;
	    private String phoneNumber;
	    private LocalDate dob;
	    private Gender gender;

	    private Integer countryId;
	    private Integer stateId;
	    private Integer cityId;
}
