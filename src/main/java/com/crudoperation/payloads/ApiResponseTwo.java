package com.crudoperation.payloads;



public class ApiResponseTwo {
    String message;
    boolean False;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isFalse() {
		return False;
	}
	public void setFalse(boolean false1) {
		False = false1;
	}
	public ApiResponseTwo(String message, boolean false1) {
		super();
		this.message = message;
		False = false1;
	}
	public ApiResponseTwo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
