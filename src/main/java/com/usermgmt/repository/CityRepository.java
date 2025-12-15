package com.usermgmt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usermgmt.entity.City;

public interface CityRepository extends JpaRepository<City, Integer>{

	public List<City> findByStateStateId(Integer stateId);

}
