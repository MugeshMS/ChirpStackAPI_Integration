package com.chirpstackAPI.dto;


import java.time.Instant;
import java.util.Map;

public class GatewayListItemDTO {

    private String tenantId;
    private String gatewayId;
    private String name;
    private String description;
    private LocationDTO location;
    private Map<String, String> properties;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastSeenAt;
    private String state; // ONLINE / OFFLINE / NEVER_SEEN
	public String getTenantId() {
		return tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	public String getGatewayId() {
		return gatewayId;
	}
	public void setGatewayId(String gatewayId) {
		this.gatewayId = gatewayId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocationDTO getLocation() {
		return location;
	}
	public void setLocation(LocationDTO location) {
		this.location = location;
	}
	public Map<String, String> getProperties() {
		return properties;
	}
	public void setProperties(Map<String, String> properties) {
		this.properties = properties;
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
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}

   
}