package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.GeoCodingResponseDTO;
import com.example.demo.dto.WeatherDataApiResponseDTO;
import com.example.demo.dto.WeatherResponseDTO;

@Service
public class WeatherService {
	
	
	
	private final WebClient weatherWebClient;
	private final WebClient geoCodingWebClient;
	

	
	public WeatherService(WebClient weatherWebClient, WebClient geoCodingWebClient) {
		super();
		this.weatherWebClient = weatherWebClient;
		this.geoCodingWebClient = geoCodingWebClient;
	}

	
	public GeoCodingResponseDTO.Location getGeoCodingData(String location )
	{
		//https://geocoding-api.open-meteo.com/v1/search?name=Chennai&count=1&language=en
			
		GeoCodingResponseDTO geoCodingResponseDTO 
					= geoCodingWebClient.get().uri(uriBuilder -> uriBuilder.path("/v1/search")
							.queryParam("name", location)
							.queryParam("count", "1")
							.queryParam("language", "en")
							.build())
					.retrieve()
					.bodyToMono(GeoCodingResponseDTO.class)
					.block();
		
		return geoCodingResponseDTO.getResults().get(0);
		
	}
	
	public WeatherResponseDTO getWeatherData(String location )
	{
		GeoCodingResponseDTO.Location latlong = getGeoCodingData( location );
		
		return getWeatherData(latlong.getLatitude(),latlong.getLongitude());
		
	}

	public WeatherResponseDTO getWeatherData(double latitude, double longitude )
	{
		//https://api.open-meteo.com/v1/forecast?latitude=13.08784&longitude=80.27847&current_weather=true
		
		WeatherDataApiResponseDTO weatherDataApiResponseDTO 
					= weatherWebClient.get().uri(uriBuilder -> uriBuilder.path("/v1/forecast")
							.queryParam("latitude", latitude)
							.queryParam("longitude", longitude)
							.queryParam("current_weather", "true")
							.build())
					.retrieve()
					.bodyToMono(WeatherDataApiResponseDTO.class)
					.block();
		
		return weatherDataApiResponseDTO.getWeatherResponseDTO();
		
	}
}
