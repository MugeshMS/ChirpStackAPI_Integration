package com.chirpstackAPI.dto;


import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class GatewayDTO {
	
	@NotBlank(message = "gatewayId is required")
    @Pattern(
        regexp = "^[0-9a-fA-F]{16}$",
        message = "gatewayId must be a valid EUI64 (16 hex characters)"
    )
    private String gatewayId;
	
	@NotBlank(message = "name is required")
    private String name;
    private String description;
    private LocationDTO location;
    
    @NotNull(message = "tenantId is required")
    private String tenantId;
    private Map<String, String> tags;
    private Map<String, String> metadata;
    
    @Positive(message = "statsInterval must be positive")
    private Integer statsInterval;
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
	public String getTenantId() {
		return tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	public Map<String, String> getTags() {
		return tags;
	}
	public void setTags(Map<String, String> tags) {
		this.tags = tags;
	}
	public Map<String, String> getMetadata() {
		return metadata;
	}
	public void setMetadata(Map<String, String> metadata) {
		this.metadata = metadata;
	}
	public Integer getStatsInterval() {
		return statsInterval;
	}
	public void setStatsInterval(Integer statsInterval) {
		this.statsInterval = statsInterval;
	}


}

