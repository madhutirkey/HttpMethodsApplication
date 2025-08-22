package com.crudoperation.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;

import javax.validation.Constraint;
import javax.validation.Payload;

import com.crudoperation.config.ClientIdValidator;

@Constraint(validatedBy = ClientIdValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValiClientId {
	String message() default "Client Id is invalid or null";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    //boolean decimal() default false;
}
