package com.chirpstackAPI.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chirpstackAPI.client.ChirpStackApiClient;
import com.chirpstackAPI.dto.CreateGatewayRequestDTO;
import com.chirpstackAPI.dto.GetGatewayResponseDTO;
import com.chirpstackAPI.dto.ListGatewaysResponseDTO;
import com.chirpstackAPI.dto.UpdateGatewayRequestDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/gateways")
public class GatewayController {

    private final ChirpStackApiClient client;

    public GatewayController(ChirpStackApiClient client) {
        this.client = client;
    }

    // GET gateway by ID (DTO-based)
    @GetMapping("/{gatewayId}")
    public ResponseEntity<GetGatewayResponseDTO> getGateway(
            @PathVariable String gatewayId) {

        GetGatewayResponseDTO response = client.getGatewayById(gatewayId);

        return ResponseEntity.ok(response);
    }
    
    //Get the List of Gateways
    @GetMapping
    public ResponseEntity<ListGatewaysResponseDTO> listGateways(
            @RequestParam String tenantId,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset) {

        ListGatewaysResponseDTO response =
                client.listGateways(tenantId, limit, offset);

        return ResponseEntity.ok(response);
    }
    
    // Create Gateway
    @PostMapping
    public ResponseEntity<Void>createGateway( @Valid
    		@RequestBody CreateGatewayRequestDTO request){
    	client.createGateway(request);
    	return ResponseEntity.ok().build();
    }
    
    // Update Gateway
    @PutMapping("/{gatewayId}")
    public ResponseEntity<Void>updateGateway(@PathVariable String gatewayId,@RequestBody UpdateGatewayRequestDTO request){
    	client.updateGateway(gatewayId, request);
    	return ResponseEntity.ok().build();
    }
    
    // Delete Gateway
    @DeleteMapping("/{gatewayId}")
    public ResponseEntity<Void>deleteGateway(@PathVariable String gatewayId){
    	client.deleteGateway(gatewayId);
    	return ResponseEntity.ok().build();
    }
   
}
