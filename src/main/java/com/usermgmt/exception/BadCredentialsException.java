package com.usermgmt.exception;

public class BadCredentialsException extends RuntimeException {
	
	private static final long serialVersionUID = -5409983128155863393L;

	public BadCredentialsException(String msg)
	{
		super(msg);
	}
}
