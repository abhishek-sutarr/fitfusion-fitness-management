package com.CN.FitFusion.dto;

import com.CN.FitFusion.dto.JwtResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtResponse {

	private String jwtToken;
}
