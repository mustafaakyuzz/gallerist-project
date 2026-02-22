package com.mustafa.exception;

import lombok.Getter;

@Getter
public enum MessageType {

	NO_RECORD_EXIST("1004", "Kayıt Bulunamadı"),
	TOKEN_IS_EXPIRED("1005", "Token Suresi Bitmistir"),
	USERNAME_NOT_FOUND("1006", "Username Bulunamadi"),
	USERNAME_OR_PASSWORD_INVALID("1007", "Username veya Password Hatali"),
	REFRESH_TOKEN_NOT_FOUND("1008", "Refresh Token Bulunamadi"),
	REFRESH_TOKEN_IS_EXPIRED("10090", "Refresh Token is Expired"),
	CURRENCY_RATE_IS_OCCURED("1010", "Could not Get Currency Rate"),
	CUSTOMER_AMOUNT_IS_NOT_ENOUGH("1011", "Customers amount is not enough"),
	CAR_STATUS_IS_ALREADY_SALED("1012", "Car is already saled"),
	GENERAL_EXCEPTION("9999", "Genel Bir Hata Oluştu");
	
	
	private String code;
	
	private String message;
	
	MessageType(String code, String message) {
		this.code = code;
		this.message = message;
	}
}
