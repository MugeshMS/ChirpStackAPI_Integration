package com.chirpstackAPI.dto;

import java.util.List;

public class ListGatewaysResponseDTO {

    private int totalCount;
    private List<GatewayListItemDTO> result;
	public int getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	public List<GatewayListItemDTO> getResult() {
		return result;
	}
	public void setResult(List<GatewayListItemDTO> result) {
		this.result = result;
	}

    
}