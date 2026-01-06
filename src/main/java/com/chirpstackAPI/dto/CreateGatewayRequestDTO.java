package com.chirpstackAPI.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateGatewayRequestDTO {
	
	@NotNull(message = "gateway object is required")
	@Valid
    private GatewayDTO gateway;

    public GatewayDTO getGateway() {
        return gateway;
    }

    public void setGateway(GatewayDTO gateway) {
        this.gateway = gateway;
    }
}

