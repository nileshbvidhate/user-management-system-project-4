package com.usermgmt.service;

import java.util.List;

import com.usermgmt.dto.CityResponseDto;
import com.usermgmt.dto.CountryResponseDto;
import com.usermgmt.dto.QuoteApiResponseDto;
import com.usermgmt.dto.StateResponseDto;
import com.usermgmt.dto.UserRequestDto;
import com.usermgmt.dto.UserResponseDto;


public interface UserService {
	
	public boolean register(UserRequestDto userRequestDto);
	
	public boolean isUniqueEmail(String email);
	
	public List<CountryResponseDto> getAllCountries();
	
	public List<StateResponseDto> getAllStatesByCountryId(Integer countryId);
	
	public List<CityResponseDto> GetAllCitiesByStateId(Integer stateId);
	
	public UserResponseDto login(String email, String password);
	
	public Boolean resetPwd(String email ,String password);
	
	public QuoteApiResponseDto getQuote();
}
