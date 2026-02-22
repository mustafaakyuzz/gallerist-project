package com.mustafa.controller;

import com.mustafa.dto.AuthRequest;
import com.mustafa.dto.AuthResponse;
import com.mustafa.dto.DtoUser;
import com.mustafa.dto.RefreshTokenRequest;

public interface IRestAuthenticationController {

	public RootEntity<DtoUser> register(AuthRequest input);
	
	public RootEntity<AuthResponse> authenticate(AuthRequest input);
	
	public RootEntity<AuthResponse> refreshToken(RefreshTokenRequest input);
}
