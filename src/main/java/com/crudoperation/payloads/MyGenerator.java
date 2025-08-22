package com.crudoperation.payloads;

import java.math.BigInteger;
import org.hibernate.Session;
import org.hibernate.tuple.ValueGenerator;

public class MyGenerator implements ValueGenerator<Long>{
	public Long generateValue(Session session, Object owner)
	   {
	      return (
	         (BigInteger) session
	            .createNativeQuery("select nextval('hibernate_sequence')")
	            .getSingleResult()
	         ).longValue();
	   }

}
