package com.example.demo.dto;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class GeoCodingResponseDTO {

	
	private List<Location> results;
	
	@Data
	public static class Location {
		
		private double latitude;
		private double longitude;
	}
	
}
