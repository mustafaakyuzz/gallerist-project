package com.mustafa.service;

import com.mustafa.dto.DtoSaledCar;
import com.mustafa.dto.DtoSaledCarIU;

public interface ISaledCarService {

	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU);
}
