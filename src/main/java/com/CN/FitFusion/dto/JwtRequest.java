package com.CN.FitFusion.dto;

import com.CN.FitFusion.dto.JwtRequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JwtRequest {

    private String username;
	
	private String password;
}
