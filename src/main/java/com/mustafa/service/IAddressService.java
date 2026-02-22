package com.mustafa.service;

import java.util.List;

import com.mustafa.dto.DtoAddress;
import com.mustafa.dto.DtoAddressIU;

public interface IAddressService {

	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU);
	
	public List<DtoAddress> getAllAddress();
	
	public DtoAddress getAddressById(Long id);
	
	public void deleteAddress(Long id);
	
	public DtoAddress updateAddress(Long id, DtoAddressIU dtoAddressIU);
}
