package com.usermgmt.restcontroller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.usermgmt.dto.ApiResponse;
import com.usermgmt.dto.CityResponseDto;
import com.usermgmt.dto.CountryResponseDto;
import com.usermgmt.dto.LoginRequestDto;
import com.usermgmt.dto.QuoteApiResponseDto;
import com.usermgmt.dto.ResetPasswordDto;
import com.usermgmt.dto.StateResponseDto;
import com.usermgmt.dto.UserRequestDto;
import com.usermgmt.dto.UserResponseDto;
import com.usermgmt.service.UserService;

@RestController
public class UserRestController {

	@Autowired
	private UserService userService;
	
	
	@GetMapping("/countries")
	public ResponseEntity<ApiResponse<List<CountryResponseDto>>> getAllCountries(){
		
		List<CountryResponseDto> countries = userService.getAllCountries();
		
		ApiResponse<List<CountryResponseDto>> response = new ApiResponse<>();
		
		if(countries.isEmpty())
		{
//			Way -1
//			response.setStatus(204);
//			response.setMessage("Countreis are not available");
//			response.setData(null);
//			
//			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
//			
//			According to HTTP standards:
//			204 No Content must NOT contain a response body that's why we cant use first way
			
			
//			Way - 2
//			Most of the developers does not return the body for NO_CONTENT 
//			They just returns :
			
//			return ResponseEntity.noContent().build();
			
//			but this breaks the pattern of the response (loose the response format). that's why we cant use second way also.
			
//			Way -3
//			Industry Standard : We have to send a response with 200 OK status with empty list.
			response.setStatus(200);
			response.setMessage("Countreis are not available");
			response.setData(null);
			
			return ResponseEntity.ok(response);
		}
		else
		{
			response.setStatus(200);
			response.setMessage("Countries fetched successfully.");
			response.setData(countries);
			
			return ResponseEntity.status(HttpStatus.OK).body(response); 
//			return ResponseEntity.ok(response); both are the same ()shorter code for HTTP Status OK
		} 
	}
	
	@GetMapping("/states/{countryId}")
	public ResponseEntity<ApiResponse<List<StateResponseDto>>> getAllStatesByCountryId(@PathVariable Integer countryId){
		
		List<StateResponseDto> states = userService.getAllStatesByCountryId(countryId);
		
		ApiResponse<List<StateResponseDto>> response = new ApiResponse<>();
		
		if(states.isEmpty())
		{
			response.setStatus(200);
			response.setMessage("States are not available");
			response.setData(null);
			
			return ResponseEntity.ok(response);
		}
		else
		{
			response.setStatus(200);
			response.setMessage("States fetched Successfully.");
			response.setData(states);
			
			return ResponseEntity.ok(response);
		}
	}
	
	@GetMapping("cities/{stateId}")
	public ResponseEntity<ApiResponse<List<CityResponseDto>>> getAllCitiesByStateId(@PathVariable Integer stateId){
		
		List<CityResponseDto> cities = userService.GetAllCitiesByStateId(stateId);
		
		ApiResponse<List<CityResponseDto>> response = new ApiResponse<>();
		
//		if(cities.isEmpty())
//		{
//			response.setStatus(200);
//			response.setMessage("Cities are not available");
//			response.setData(null);
//			
//			return ResponseEntity.ok(response);
//		}
//		else
//		{
//			response.setStatus(200);
//			response.setMessage("Cities fetched successfully.");
//			response.setData(cities);
//			
//			return ResponseEntity.ok(response);
//		}
		
		
		
//		Shorter way to write above commented code
		
		response.setStatus(HttpStatus.OK.value()); 
		response.setStatus(200);// both line have same meaning
		response.setMessage("Cities Fetched Successfully.");
		response.setData(cities);
		
		return ResponseEntity.ok(response);
	}
	
//	When URL contains more than one word use the kabab-case
//	EX. /get-all-countries
	@GetMapping("/check-email")
	public ResponseEntity<ApiResponse<Boolean>> isUniqueEmail(@RequestParam String email){
		
//		We use @PathVariable to identify a specific resource and 
//		@RequestParam to pass input or filter values. Since email is only a validation input and not a resource, @RequestParam is the correct choice.
		
		boolean uniqueEmail = userService.isUniqueEmail(email);
		ApiResponse<Boolean> response = new ApiResponse<>();
		
		if(uniqueEmail){
			response.setStatus(HttpStatus.OK.value());
			response.setMessage("Email is Unique");
			response.setData(true);
		}
		else {
			response.setStatus(HttpStatus.OK.value());
			response.setMessage("Email already exists.");
			response.setData(false);
		}
		
		 return ResponseEntity.ok(response);
	}
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<Boolean>> register(@RequestBody UserRequestDto userRequestDto ){
		
		boolean isRegistered = userService.register(userRequestDto);
		
		ApiResponse<Boolean> response = new ApiResponse<>();
		
		if(isRegistered)
		{
			response.setStatus(HttpStatus.CREATED.value());
//			response.setStatus(201);
			response.setMessage("Account created successfully.");
			response.setData(true);
			
			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		}
		else
		{
			response.setStatus(HttpStatus.BAD_REQUEST.value());
			response.setMessage("Failed to create account.");
			response.setData(false);
			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		}
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<UserResponseDto>> login(@RequestBody LoginRequestDto loginRequestDto){
		
		UserResponseDto user = userService.login(loginRequestDto.getEmail(), loginRequestDto.getPwd());
		
		ApiResponse<UserResponseDto> response = new ApiResponse<>();
		
		response.setStatus(HttpStatus.OK.value());
		response.setMessage("Login Success");
		response.setData(user);
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@PostMapping("reset-pwd")
	public ResponseEntity<ApiResponse<Boolean>> resetPassword(@RequestBody ResetPasswordDto resetPasswordDto){
		
		Boolean isReseted = userService.resetPwd(resetPasswordDto.getEmail(), resetPasswordDto.getPwd());
		
		ApiResponse<Boolean> response = new ApiResponse<>();
		
		response.setStatus(HttpStatus.OK.value());
		response.setMessage("Password reset Successful");
		response.setData(isReseted);
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/quote")
	public ResponseEntity<ApiResponse<QuoteApiResponseDto>> getQuote(){
		
		QuoteApiResponseDto quote = userService.getQuote();
		
		ApiResponse<QuoteApiResponseDto> response = new ApiResponse<>();
		
		response.setStatus(HttpStatus.OK.value());
		response.setMessage("Quote fetched Successfully");
		response.setData(quote);
		
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}


