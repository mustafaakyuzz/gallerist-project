package com.mustafa.service.impl;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mustafa.dto.CurrencyRatesResponse;
import com.mustafa.exception.BaseException;
import com.mustafa.exception.ErrorMessage;
import com.mustafa.exception.MessageType;
import com.mustafa.service.ICurrencyRatesService;

@Service
public class CurrencyRatesServiceImpl implements ICurrencyRatesService{

	@Override
	public CurrencyRatesResponse getCurrencyRates(String startDate, String endDate) {
		
		String rootUrl = "https://evds2.tcmb.gov.tr/service/evds/";
		String series = "TP.DK.USD.A";
		String type = "json";
		
		String endpoint = rootUrl + "series=" + series + "&startDate=" + startDate + "&endDate=" + endDate + "&type=" + type;
		
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set("key", "");		// Your API KEY evds2 in second parameter
		
		HttpEntity<?> httpEntity = new HttpEntity<>(httpHeaders);
		
		try {
			RestTemplate restTemplate = new RestTemplate();
			
			ResponseEntity<CurrencyRatesResponse> response = restTemplate.exchange(endpoint, HttpMethod.GET, httpEntity, 
					new ParameterizedTypeReference<CurrencyRatesResponse>() {
					});
			if(response.getStatusCode().is2xxSuccessful()) {
				return response.getBody();
			}
		} catch (Exception e) {
			throw new BaseException(new ErrorMessage(MessageType.CURRENCY_RATE_IS_OCCURED, e.getMessage()));
		}
		return null;
	}

}
