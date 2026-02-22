package com.mustafa.service;

import java.util.List;

import com.mustafa.dto.DtoAccount;
import com.mustafa.dto.DtoAccountIU;

public interface IAccountService {

	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU);
	
	public List<DtoAccount> getAllAccounts();
	
	public DtoAccount getAccountById(Long id);
	
	public void deleteAccount(Long id);
	
	public DtoAccount updateAccount(Long id, DtoAccountIU dtoAccountIU);
}
