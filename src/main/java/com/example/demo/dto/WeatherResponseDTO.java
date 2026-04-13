package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponseDTO {
	
	 
	
	//"time":"2026-02-07T05:45","interval":900,"temperature":29.0,"windspeed":8.4,
	//"winddirection":40,"is_day":1,"weathercode":2
	@JsonProperty("time")
	private String time;
	
	@JsonProperty("temperature")
	private String temperature;
	
	@JsonProperty("windspeed")
	private String windspeed;
	
	@JsonProperty("weathercode")
	private String weathercode;
	
	private String weatherDescription;
	private String weatherIcon;
	
	
}
