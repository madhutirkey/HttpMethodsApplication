package com.crudoperation.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;

@Aspect
@Component
@Log4j2
public class ExceptionLoggingAdvice {
//	@AfterThrowing(value="@annotation(com.crudoperation.annotation.ExceptionInfo)", throwing="exception")
//	 public void exceptionAdvice(JoinPoint joinPoint, Exception exception) {
//		 int index=joinPoint.getSignature().getDeclaringType().toString().lastIndexOf(".");
//		 String className=joinPoint.getSignature().getDeclaringTypeName().toString().substring(index+1);
//		 log.info("-Exception Description:{} occured in {} method from {}", exception.toString()
//				 , joinPoint.getSignature().getName(),className    );
//		 log.info("Exception occured", exception);
//		 
//	 }
	 
	 @SneakyThrows
	 @Around(value="@annotation(com.crudoperation.annotation.RepositoryInfo)")
	 public Object exceptionTime(ProceedingJoinPoint point) {
		 long startTime= System.currentTimeMillis();
		 Object object =point.proceed();
		 long endtime=System.currentTimeMillis();
		 log.info("Class Name: " + point.getSignature().getDeclaringTypeName() +". Method Name: "+
		 point.getSignature().getName() + " . Time taken for execution is :" + (endtime-startTime) +"ms");
		 return object;
		 
	 }
}
