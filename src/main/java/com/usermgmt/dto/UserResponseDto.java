package com.usermgmt.dto;

import java.time.LocalDate;
import com.usermgmt.enums.Gender;

import lombok.Data;

@Data
public class UserResponseDto {
	private Integer userId;
    private String name;
    private String email;
    private String phoneNumber;
    private LocalDate dob;
    private Gender gender;

    private String countryName;
    private String stateName;
    private String cityName;
}
