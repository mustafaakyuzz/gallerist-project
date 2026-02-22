package com.mustafa.service.impl;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mustafa.dto.DtoAccount;
import com.mustafa.dto.DtoAddress;
import com.mustafa.dto.DtoCustomer;
import com.mustafa.dto.DtoCustomerIU;
import com.mustafa.exception.BaseException;
import com.mustafa.exception.ErrorMessage;
import com.mustafa.exception.MessageType;
import com.mustafa.model.Account;
import com.mustafa.model.Address;
import com.mustafa.model.Customer;
import com.mustafa.repository.AccountRepository;
import com.mustafa.repository.AddressRepository;
import com.mustafa.repository.CustomerRepository;
import com.mustafa.service.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService{

	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private AddressRepository addressRepository;

	private Customer createCustomer(DtoCustomerIU dtoCustomerIU) {
		
		Optional<Address> optAddress = addressRepository.findById(dtoCustomerIU.getAddressId());
		if(optAddress.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAddressId().toString()));
		}
		
		Optional<Account> optAccount = accountRepository.findById(dtoCustomerIU.getAccountId());
		if(optAccount.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAccountId().toString()));
		}
		
		Customer customer = new Customer();
		customer.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoCustomerIU, customer);
		customer.setAccount(optAccount.get());
		customer.setAddress(optAddress.get());
		
		return customer;
	}
	
	@Override
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
		
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAccount dtoAccount = new DtoAccount();
		DtoAddress dtoAddress = new DtoAddress();
		
		Customer savedCustomer = customerRepository.save(createCustomer(dtoCustomerIU));
		BeanUtils.copyProperties(savedCustomer, dtoCustomer);
		BeanUtils.copyProperties(savedCustomer.getAccount(), dtoAccount);
		BeanUtils.copyProperties(savedCustomer.getAddress(), dtoAddress);
		
		dtoCustomer.setAccount(dtoAccount);
		dtoCustomer.setAddress(dtoAddress);
		
		return dtoCustomer;
	}
	
	
}
