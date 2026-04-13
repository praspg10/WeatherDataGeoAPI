package com.example.demo.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

	
	@Bean
	public WebClient weatherWebClient(WebClient.Builder webClientBuilder)
	{
		//https://api.open-meteo.com/v1/forecast?latitude=13.08784&longitude=80.27847&current_weather=true
		return webClientBuilder.baseUrl("https://api.open-meteo.com").build();
	}
	
	
	@Bean
	public WebClient geoCodingWebClient(WebClient.Builder webClientBuilder)
	{
		//https://geocoding-api.open-meteo.com/v1/search?name=Chennai&count=1&language=en
		return webClientBuilder.baseUrl("https://geocoding-api.open-meteo.com").build();
	}
}
