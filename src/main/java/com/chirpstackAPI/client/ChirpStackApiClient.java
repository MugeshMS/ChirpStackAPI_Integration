package com.chirpstackAPI.client;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import com.chirpstackAPI.dto.CreateGatewayRequestDTO;
import com.chirpstackAPI.dto.GetGatewayResponseDTO;
import com.chirpstackAPI.dto.ListGatewaysResponseDTO;
import com.chirpstackAPI.dto.UpdateGatewayRequestDTO;
import com.chirpstackAPI.exception.ChirpStackException;
@Component
public class ChirpStackApiClient {

    @Value("${chirpstack.base-url}")
    private String baseUrl;

    @Value("${chirpstack.api-token}")
    private String apiToken;

    private final RestTemplate restTemplate;

    public ChirpStackApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GetGatewayResponseDTO getGatewayById(String gatewayId) {

        String url = baseUrl + "/api/gateways/" + gatewayId;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiToken.trim());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<GetGatewayResponseDTO> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        GetGatewayResponseDTO.class
                );

        return response.getBody();
    }
    
    
    // Client for retriving List of Gateway
    public ListGatewaysResponseDTO listGateways(
            String tenantId,
            int limit,
            int offset) {

        String url = baseUrl + "/api/gateways"
                + "?tenant_id=" + tenantId
                + "&limit=" + limit
                + "&offset=" + offset;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiToken.trim());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<ListGatewaysResponseDTO> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        ListGatewaysResponseDTO.class
                );

        return response.getBody();
    }
    // Create Gateway client
    public void createGateway(CreateGatewayRequestDTO request) {

        String url = baseUrl + "/api/gateways";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiToken.trim());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateGatewayRequestDTO> entity =
                new HttpEntity<>(request, headers);
        try {
        	restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                Void.class
        );
        	}catch(HttpServerErrorException e) {
        		throw new ChirpStackException(
        			    HttpStatus.valueOf(e.getStatusCode().value()),
        			    e.getResponseBodyAsString()
        			);
        	}
    }
    // Update Gateway client Method
    public void updateGateway(String gatewayId,UpdateGatewayRequestDTO request) {
    	 String url = baseUrl + "/api/gateways/"+gatewayId;

         HttpHeaders headers = new HttpHeaders();
         headers.setBearerAuth(apiToken.trim());
         headers.setContentType(MediaType.APPLICATION_JSON);

         HttpEntity<UpdateGatewayRequestDTO> entity =
                 new HttpEntity<>(request, headers);
         try {
         restTemplate.exchange(
                 url,
                 HttpMethod.PUT,
                 entity,
                 Void.class
         );
         }catch(HttpServerErrorException e) {
     		throw new ChirpStackException(
    			    HttpStatus.valueOf(e.getStatusCode().value()),
    			    e.getResponseBodyAsString()
    			);
    	}
    }
    // Delete Gateway Client method
    public void deleteGateway(String gatewayId) {
    	String url = baseUrl+"/api/gateways/"+gatewayId;
    	HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiToken.trim());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> entity =
                new HttpEntity<>(headers);
        try {
        restTemplate.exchange(
                url,
                HttpMethod.DELETE,
                entity,
                Void.class
        );
        }catch(HttpServerErrorException e) {
    		throw new ChirpStackException(
    			    HttpStatus.valueOf(e.getStatusCode().value()),
    			    e.getResponseBodyAsString()
    			);
    	}
    	
    }
   

}

