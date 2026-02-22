package com.mustafa.controller;

import com.mustafa.dto.DtoCustomer;
import com.mustafa.dto.DtoCustomerIU;

public interface IRestCustomerController {

	public RootEntity<DtoCustomer> saveCustomer(DtoCustomerIU dtoCustomerIU);
}
