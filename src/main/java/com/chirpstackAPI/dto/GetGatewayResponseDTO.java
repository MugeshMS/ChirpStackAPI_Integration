package com.chirpstackAPI.dto;
import java.time.Instant;

public class GetGatewayResponseDTO {

    private GatewayDTO gateway;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastSeenAt;
	public GatewayDTO getGateway() {
		return gateway;
	}
	public void setGateway(GatewayDTO gateway) {
		this.gateway = gateway;
	}
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	public Instant getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Instant updatedAt) {
		this.updatedAt = updatedAt;
	}
	public Instant getLastSeenAt() {
		return lastSeenAt;
	}
	public void setLastSeenAt(Instant lastSeenAt) {
		this.lastSeenAt = lastSeenAt;
	}

  
}
