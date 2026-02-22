package com.mustafa.controller;

import com.mustafa.dto.DtoCar;
import com.mustafa.dto.DtoCarIU;

public interface IRestCarController {

	public RootEntity<DtoCar> savedCar(DtoCarIU dtoCarIU);
}
