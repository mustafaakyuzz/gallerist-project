package com.mustafa.service;

import com.mustafa.dto.DtoCustomer;
import com.mustafa.dto.DtoCustomerIU;

public interface ICustomerService {

	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);
}
