package com.crudoperation.exception;

import java.util.HashMap;
import java.util.Map;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.crudoperation.payloads.ApiResponse;
import com.crudoperation.payloads.ApiResponseTwo;

@RestControllerAdvice
public class GlobalExceptionHandler {

//	// handling specific exception
//	@ExceptionHandler(ResourceNotFoundException.class)
//	public ResponseEntity<?> resourceNotFoundHandling(ResourceNotFoundException exception, WebRequest request){
//		ErrorDetails errorDetails = 
//				new ErrorDetails(new Date(), exception.getMessage(), request.getDescription(false));
//		return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
//	}
//
//	// handling global exception
//	
//	@ExceptionHandler(Exception.class)
//	public ResponseEntity<?> globalExceptionHandling(Exception exception, WebRequest request){
//		ErrorDetails errorDetails = 
//				new ErrorDetails(new Date(), exception.getMessage(), request.getDescription(false));
//		return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
//	}
//	//hadling custom validation errors
//	@ExceptionHandler(MethodArgumentNotValidException.class)
//	public ResponseEntity<?> customValidationErrorHandling(MethodArgumentNotValidException exception){
//		ErrorDetails errorDetails = 
//				new ErrorDetails(new Date(), "validation Error",exception.getBindingResult().getFieldError().getDefaultMessage());
//		return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
//	}
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> customValidationErrorHandling(MethodArgumentNotValidException exception){

	   Map<String,String> errormap=new HashMap<>();
	   exception.getBindingResult().getFieldErrors().forEach(error->{
		   errormap.put(error.getField(),error.getDefaultMessage());
	   });
	   return errormap;
	}
	//or
//	@ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, String>> customValidationErrorHandling(MethodArgumentNotValidException exception){
//
//	   Map<String,String> errormap=new HashMap<>();
//	   exception.getBindingResult().getFieldErrors().forEach(error->{
//		   errormap.put(error.getField(),error.getDefaultMessage());
//	   });
//	   //return errormap;
//	   return new ResponseEntity<Map<String, String>>(errormap,HttpStatus.BAD_REQUEST);
//	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponseTwo> resourceNotFoundExceptionHandler(ResourceNotFoundException e){
		String message=e.getMessage();
		ApiResponseTwo apiresponse=new ApiResponseTwo(message,false);
		return new ResponseEntity<ApiResponseTwo>(apiresponse,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ConstraintViolationException.class)
	//@ResponseStatus(HttpStatus.BAD_REQUEST)
	ResponseEntity<String> handleConstraintViolationException(ConstraintViolationException ex){
		return new ResponseEntity<>("Error :" +ex.getMessage(),HttpStatus.BAD_REQUEST);
	}
	
	
	  
}
