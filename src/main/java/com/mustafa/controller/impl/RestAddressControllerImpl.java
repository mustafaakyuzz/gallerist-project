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

import com.mustafa.controller.IRestAddressController;
import com.mustafa.controller.RestBaseController;
import com.mustafa.controller.RootEntity;
import com.mustafa.dto.DtoAddress;
import com.mustafa.dto.DtoAddressIU;
import com.mustafa.service.IAddressService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/address")
public class RestAddressControllerImpl extends RestBaseController implements IRestAddressController{

	@Autowired
	private IAddressService addressService;
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoAddress> saveAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU) {
		return ok(addressService.saveAddress(dtoAddressIU));
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public void deleteAddress(@PathVariable(name = "id" )Long id) {
		addressService.deleteAddress(id);
	}

	@PutMapping("/update/{id}")
	@Override
	public DtoAddress updateAddress(@PathVariable(name = "id") Long id, @RequestBody DtoAddressIU dtoAddressIU) {
		return addressService.updateAddress(id, dtoAddressIU);
	}

	@GetMapping("/list")
	@Override
	public List<DtoAddress> getAllAddresses() {
		return addressService.getAllAddress();
	}

	@GetMapping("/list/{id}")
	@Override
	public DtoAddress getAddressById(@PathVariable(name = "id") Long id) {
		return addressService.getAddressById(id);
	}

}
