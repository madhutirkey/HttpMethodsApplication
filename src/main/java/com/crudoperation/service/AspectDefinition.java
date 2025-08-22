//package com.crudoperation.service;
//
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.support.rowset.SqlRowSet;
//
//import com.crudoperation.entity.Product;
//
//@Aspect
//@Configuration
//public class AspectDefinition {
//
//    @Autowired
//    JdbcTemplate jdbcTemplate;
//
//
//    //@Before("execution(* org.hibernate.session.save(..))") Use this for Hibernate.(also include session.save())
//    @Before("execution(* org.springframework.data.repository.CrudRepository.save(..))") //This is for JPA.
//    public void generateSequence(JoinPoint joinPoint){
//
//        Object [] aragumentList=joinPoint.getArgs(); //Getting all arguments of the save
//        for (Object arg :aragumentList ) {
//            if (arg.getClass().isAnnotationPresent(Product.class)){ // getting the Entity class
//
//                Field[] fields = arg.getClass().getDeclaredFields();
//                for (Field field : fields) {
//                    if (field.isAnnotationPresent(InjectSequenceValue.class)) { //getting annotated fields
//
//                        field.setAccessible(true); 
//                        try {
//                            if (field.get(arg) == null){ // Setting the next value
//                                String sequenceName=field.getAnnotation(InjectSequenceValue.class).sequencename();
//                                long nextval=getNextValue(sequenceName);
//                                System.out.println("Next value :"+nextval); //TODO remove sout.
//                                field.set(arg, nextval);
//                            }
//
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                        }
//                    }
//                }
//            }
//
//        }
//    }
//
//    /**
//     * This method fetches the next value from sequence
//     * @param sequence
//     * @return
//     */
//
//    public long getNextValue(String sequence){
//        long sequenceNextVal=0L;
//
//        SqlRowSet sqlRowSet= jdbcTemplate.queryForRowSet("SELECT "+sequence+".NEXTVAL as value FROM DUAL");
//        while (sqlRowSet.next()){
//            sequenceNextVal=sqlRowSet.getLong("value");
//
//        }
//        return  sequenceNextVal;
//    }
//}
