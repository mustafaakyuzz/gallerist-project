package com.mustafa.controller;

import com.mustafa.dto.DtoGallerist;
import com.mustafa.dto.DtoGalleristIU;

public interface IRestGalleristController {
	public RootEntity<DtoGallerist> saveGallerist(DtoGalleristIU dtoGalleristIU);
}
