package com.mustafa.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mustafa.dto.DtoAddress;
import com.mustafa.dto.DtoAddressIU;
import com.mustafa.exception.BaseException;
import com.mustafa.exception.ErrorMessage;
import com.mustafa.exception.MessageType;
import com.mustafa.model.Address;
import com.mustafa.repository.AddressRepository;
import com.mustafa.service.IAddressService;

@Service
public class AddressServiceImpl implements IAddressService{

	@Autowired
	private AddressRepository addressRepository;
	
	private Address createAddress(DtoAddressIU dtoAddressIU) {
		Address address = new Address();
		address.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAddressIU, address);
		return address;
	}
	
	@Override
	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU) {
		DtoAddress dtoAddress = new DtoAddress();
		
		Address savedAddress = addressRepository.save(createAddress(dtoAddressIU));
		BeanUtils.copyProperties(savedAddress, dtoAddress);
		return dtoAddress;
	}

	@Override
	public void deleteAddress(Long id) {
		Optional<Address> optional = addressRepository.findById(id);
		if(optional.isPresent()) {
			addressRepository.delete(optional.get());
		}
	}

	@Override
	public DtoAddress updateAddress(Long id, DtoAddressIU dtoAddressIU) {

		DtoAddress dtoAddress = new DtoAddress();
		Optional<Address> optional = addressRepository.findById(id);
		if (optional.isPresent()) {
			Address dbAddress = optional.get();
			
			dbAddress.setCity(dtoAddressIU.getCity());
			dbAddress.setDistrict(dtoAddressIU.getDistrict());
			dbAddress.setNeighborhood(dtoAddressIU.getNeighborhood());
			dbAddress.setStreet(dtoAddressIU.getStreet());
			dbAddress.setCreateTime(new Date());
			
			Address updatedAddress = addressRepository.save(dbAddress);
			BeanUtils.copyProperties(updatedAddress, dtoAddress);
			
			return dtoAddress;
		}
		else {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
	}

	@Override
	public List<DtoAddress> getAllAddress() {
		List<DtoAddress> dtoList = new ArrayList<>();
		List<Address> addressList = addressRepository.findAllAddressesSql();
		
		for(Address address : addressList) {
			DtoAddress dtoAddress = new DtoAddress();
			BeanUtils.copyProperties(address, dtoAddress);
			dtoList.add(dtoAddress);
		}
		return dtoList;
	}

	@Override
	public DtoAddress getAddressById(Long id) {
		DtoAddress dtoAddress = new DtoAddress();
		Optional<Address> optional = addressRepository.findAddressById(id);
		if(optional.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		
		Address dbAddress = optional.get();
		BeanUtils.copyProperties(dbAddress, dtoAddress);
		
		return dtoAddress;
	}
	
}
