package com.crudoperation.config;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import com.crudoperation.annotation.ValiClientId;

public class ClientIdValidator implements ConstraintValidator<ValiClientId, Date> {
    private static final String DATE_PATTERN="yyyy-MM-dd HH:mm:ss";
	@Override
	public boolean isValid(Date value, ConstraintValidatorContext context) {
		 SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
         sdf.setLenient(false);
          sdf.format(value);
          return true;
      
		
	}

	

//	@Override
//	public boolean isValid(Integer value, ConstraintValidatorContext context) {
//		return value != null;
//		
//	}
	

}
