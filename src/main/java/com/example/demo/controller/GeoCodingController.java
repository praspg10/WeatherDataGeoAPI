package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.GeoCodingResponseDTO;
import com.example.demo.dto.WeatherResponseDTO;
import com.example.demo.service.WeatherService;

@RestController
@RequestMapping("/geocoding")
public class GeoCodingController {


	@Autowired
	private WeatherService weatherService;
	
	
	@GetMapping
	public WeatherResponseDTO getGeoCoding(@RequestParam String location) {
		
		return weatherService.getWeatherData(location);
	}
	
}
