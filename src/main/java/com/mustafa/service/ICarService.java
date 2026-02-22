package com.mustafa.service;

import com.mustafa.dto.DtoCar;
import com.mustafa.dto.DtoCarIU;

public interface ICarService {

	DtoCar saveCar(DtoCarIU dtoCarIU);
}
