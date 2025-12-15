package com.usermgmt.dto;

import lombok.Data;

@Data
public class ResetPasswordDto {
	private String email;
	private String pwd;
}
