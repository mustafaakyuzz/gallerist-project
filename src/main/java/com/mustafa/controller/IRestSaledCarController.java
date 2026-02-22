package com.mustafa.controller;

import com.mustafa.dto.DtoSaledCar;
import com.mustafa.dto.DtoSaledCarIU;

public interface IRestSaledCarController {

	public RootEntity<DtoSaledCar> buyCar(DtoSaledCarIU dtoSaledCarIU);
}
