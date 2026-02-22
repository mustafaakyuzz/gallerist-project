package com.mustafa.controller;

import com.mustafa.dto.DtoGalleristCar;
import com.mustafa.dto.DtoGalleristCarIU;

public interface IRestGalleristCarController {

	public RootEntity<DtoGalleristCar> saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}
