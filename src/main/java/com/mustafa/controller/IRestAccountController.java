package com.mustafa.controller;

import java.util.List;

import com.mustafa.dto.DtoAccount;
import com.mustafa.dto.DtoAccountIU;

public interface IRestAccountController {

	public RootEntity<DtoAccount> saveAccount(DtoAccountIU dtoAccountIU);
	
	public List<DtoAccount> getAllAccounts();
	
	public DtoAccount getAccountById(Long id);
	
	public void deleteAccount(Long id);
	
	public DtoAccount updateAccount(Long id, DtoAccountIU dtoAccountIU);
}
