package com.usermgmt.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
	private String email;
	private String pwd;
}
