package com.mustafa.service;

import com.mustafa.dto.AuthRequest;
import com.mustafa.dto.AuthResponse;
import com.mustafa.dto.DtoUser;
import com.mustafa.dto.RefreshTokenRequest;

public interface IAuthenticationService {

	public DtoUser register(AuthRequest input);
	
	public AuthResponse authenticate(AuthRequest input);
	
	public AuthResponse refreshToken(RefreshTokenRequest input);
}
