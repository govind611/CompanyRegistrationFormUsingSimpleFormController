package com.example.service;

import java.util.List;
import com.example.model.CodeSet;

public interface CodeSetService {

	List<CodeSet> getGenderList();

	List<CodeSet> getCountries();

	List<CodeSet> getAllStates();

	List<CodeSet> getAllCities();

	List<CodeSet> getStatesByCountryCode(String countryCode);

	List<CodeSet> getCitiesByStateCode(String stateCode);
}