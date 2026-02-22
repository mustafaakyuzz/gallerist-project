package com.mustafa.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mustafa.dto.DtoAccount;
import com.mustafa.dto.DtoAccountIU;
import com.mustafa.exception.BaseException;
import com.mustafa.exception.ErrorMessage;
import com.mustafa.exception.MessageType;
import com.mustafa.model.Account;
import com.mustafa.repository.AccountRepository;
import com.mustafa.service.IAccountService;

@Service
public class AccountServiceImpl implements IAccountService{

	@Autowired
	private AccountRepository accountRepository;
	
	private Account createAccount(DtoAccountIU dtoAccountIU) {
		Account account = new Account();
		account.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAccountIU, account);
		return account;
	}
	
	@Override
	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU) {
		
		DtoAccount dtoAccount = new DtoAccount();
		
		Account savedAccount = accountRepository.save(createAccount(dtoAccountIU));
		
		BeanUtils.copyProperties(savedAccount, dtoAccount);
		return dtoAccount;
	}

	@Override
	public void deleteAccount(Long id) {
		Optional<Account> optional = accountRepository.findById(id);
		if(optional.isPresent()) {
			accountRepository.delete(optional.get());
		}
	}

	@Override
	public DtoAccount updateAccount(Long id, DtoAccountIU dtoAccountIU) {
		
		DtoAccount dtoAccount = new DtoAccount();
		Optional<Account> optional = accountRepository.findById(id);
		if(optional.isPresent()) {
			Account dbAccount = optional.get();
			
			dbAccount.setAccountNo(dtoAccountIU.getAccountNo());
			dbAccount.setIban(dtoAccountIU.getIban());
			dbAccount.setAmount(dtoAccountIU.getAmount());
			dbAccount.setCurrencyType(dtoAccountIU.getCurrencyType());
			dbAccount.setCreateTime(new Date());

			Account updatedAccount = accountRepository.save(dbAccount);
			BeanUtils.copyProperties(updatedAccount, dtoAccount);
			
			return dtoAccount;
		}
		else {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
	}

	@Override
	public List<DtoAccount> getAllAccounts() {
		List<DtoAccount> dtoList = new ArrayList<>();
		List<Account> accountList = accountRepository.findAllAccountsSql();
		
		for(Account account: accountList) {
			DtoAccount dtoAccount = new DtoAccount();
			BeanUtils.copyProperties(account, dtoAccount);
			dtoList.add(dtoAccount);
		}
		return dtoList;
	}

	@Override
	public DtoAccount getAccountById(Long id) {
		DtoAccount dtoAccount = new DtoAccount();
		Optional<Account> optional = accountRepository.findAccountById(id);
		if(optional.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		
		Account dbAccount = optional.get();
		BeanUtils.copyProperties(dbAccount, dtoAccount);
		
		return dtoAccount;
	}

}
