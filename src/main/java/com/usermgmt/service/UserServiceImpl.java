package com.usermgmt.service;

import java.util.List;
import java.util.Random;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.usermgmt.dto.CityResponseDto;
import com.usermgmt.dto.CountryResponseDto;
import com.usermgmt.dto.QuoteApiResponseDto;
import com.usermgmt.dto.StateResponseDto;
import com.usermgmt.dto.UserRequestDto;
import com.usermgmt.dto.UserResponseDto;
import com.usermgmt.entity.City;
import com.usermgmt.entity.Country;
import com.usermgmt.entity.State;
import com.usermgmt.entity.User;
import com.usermgmt.exception.BadCredentialsException;
import com.usermgmt.exception.ResourceNotFoundException;
import com.usermgmt.repository.CityRepository;
import com.usermgmt.repository.CountryRepository;
import com.usermgmt.repository.StateRepository;
import com.usermgmt.repository.UserRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {


	private UserRepository userRepo;
	private CountryRepository countryRepo;
	private StateRepository stateRepo;
	private CityRepository cityRepo;

	private ModelMapper modelMapper;
	private EmailService emailService;

  

	@Override
	public boolean register(UserRequestDto userRequestDto) {
		
		User user = new User();
	    user.setName(userRequestDto.getName());
	    user.setEmail(userRequestDto.getEmail());
	    user.setPhoneNumber(userRequestDto.getPhoneNumber());
	    user.setDob(userRequestDto.getDob());
	    user.setGender(userRequestDto.getGender());
		
		user.setPwd(generateRandomPassword(8));
		user.setPwdUpdated("NO");
		
		Country country = countryRepo.findById(userRequestDto.getCountryId())
		        .orElseThrow(() -> new ResourceNotFoundException("Country not found"));
		
		State state = stateRepo.findById(userRequestDto.getStateId())
				.orElseThrow(() -> new ResourceNotFoundException("State not Found"));
		
		City city = cityRepo.findById(userRequestDto.getCityId())
				.orElseThrow(() -> new ResourceNotFoundException("City not Found"));
		
		user.setCountry(country);
		user.setState(state);
		user.setCity(city);
		
		User savedUser = userRepo.save(user);
		
		if(savedUser.getUserId() != null)
		{
			String subject = "Your account created successfully.";
			String body = "<h2> Your temporary password : "+savedUser.getPwd();
			return emailService.sendHtmlEmail(savedUser.getEmail(),subject,body);
		}
		return false;
	}
	
	@Override
	public boolean isUniqueEmail(String email) {
		
		return !userRepo.existsByEmail(email);
		
	}

	@Override
	public List<CountryResponseDto> getAllCountries() {
		
		List<Country> countries = countryRepo.findAll();

		return countries.stream()
				.map(country -> modelMapper.map(country, CountryResponseDto.class))
				.toList();
	}

	@Override
	public List<StateResponseDto> getAllStatesByCountryId(Integer countryId) {
		
		List<State> states = stateRepo.findByCountryCountryId(countryId);
		
		return states.stream()
				.map(state -> modelMapper.map(state, StateResponseDto.class))
				.toList();
	}

	@Override
	public List<CityResponseDto> GetAllCitiesByStateId(Integer stateId) {
		
		List<City> cities = cityRepo.findByStateStateId(stateId);
		
		return cities.stream()
				.map(city -> modelMapper.map(city, CityResponseDto.class))
				.toList();
	}

	@Override
	public UserResponseDto login(String email, String password) {
		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		if(!user.getPwd().equals(password))
		{
			throw new BadCredentialsException("Invalid credentials");
		}
		
		UserResponseDto userResponseDto = modelMapper.map(user, UserResponseDto.class);
		
		userResponseDto.setCountryName(user.getCountry().getCountryName());
		userResponseDto.setStateName(user.getState().getStateName());
		userResponseDto.setCityName(user.getCity().getCityName());
		
		return userResponseDto;

	}

	@Override
	public Boolean resetPwd(String email, String password) {
		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		if(user.getPwdUpdated().equals("NO"))
		{
			user.setPwd(password);
			user.setPwdUpdated("YES");
			userRepo.save(user);
			
			return true;
		}
		
		return false;
	}
	
	@Override
	public QuoteApiResponseDto getQuote() {
		
		RestTemplate restTemplate = new RestTemplate();
		
		String apiUrl = "https://dummyjson.com/quotes/random";
		
		
		QuoteApiResponseDto quote = restTemplate.getForObject(apiUrl, QuoteApiResponseDto.class);
		
		if(quote == null)
		{
			throw new ResourceNotFoundException("failed to fetched the quote");
		}
		
		return quote;
	}
	
	private String generateRandomPassword(int pwdLength) {
		
		Random random = new Random();
		StringBuilder buffer = new StringBuilder(pwdLength);
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		
		for(int i = 1; i <= pwdLength; i++)
		{
			int randomIndex = random.nextInt(characters.length());
			char ch = characters.charAt(randomIndex);
			buffer.append(ch);
		}
		return buffer.toString();
	}

}
