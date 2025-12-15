package com.usermgmt.exception;

public class ResourceNotFoundException extends RuntimeException{

	private static final long serialVersionUID = -2537666015857427584L;

	public ResourceNotFoundException(String msg) {
		super(msg);
	}
}
