package com.usermgmt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.usermgmt.entity.State;

public interface StateRepository extends JpaRepository<State, Integer> {
	public List<State> findByCountryCountryId(Integer countryId);
}
