package com.mustafa.controller;

import java.util.List;

import com.mustafa.dto.DtoAddress;
import com.mustafa.dto.DtoAddressIU;

public interface IRestAddressController {
	
	public RootEntity<DtoAddress> saveAddress(DtoAddressIU dtoAddressIU);
	
	public List<DtoAddress> getAllAddresses();
	
	public DtoAddress getAddressById(Long id);
	
	public void deleteAddress(Long id);
	
	public DtoAddress updateAddress(Long id, DtoAddressIU dtoAddressIU);
}
