package com.usermgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usermgmt.entity.Country;

public interface CountryRepository extends JpaRepository<Country, Integer> {

}
