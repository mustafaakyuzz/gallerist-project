package com.mustafa.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mustafa.controller.IRestAccountController;
import com.mustafa.controller.RestBaseController;
import com.mustafa.controller.RootEntity;
import com.mustafa.dto.DtoAccount;
import com.mustafa.dto.DtoAccountIU;
import com.mustafa.service.IAccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/account")
public class RestAccountControllerImpl extends RestBaseController implements IRestAccountController{

	@Autowired
	private IAccountService accountService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoAccount> saveAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU) {
		return ok(accountService.saveAccount(dtoAccountIU));
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public void deleteAccount(@PathVariable(name = "id") Long id) {
		accountService.deleteAccount(id);
	}

	@PutMapping("/update/{id}")
	@Override
	public DtoAccount updateAccount(@PathVariable(name = "id") Long id, @RequestBody DtoAccountIU dtoAccountIU) {
		return accountService.updateAccount(id, dtoAccountIU);
	}

	@GetMapping("/list")
	@Override
	public List<DtoAccount> getAllAccounts() {
		return accountService.getAllAccounts();
	}

	@GetMapping("/list/{id}")
	@Override
	public DtoAccount getAccountById(@PathVariable(name = "id") Long id) {
		return accountService.getAccountById(id);
	}

	
}
