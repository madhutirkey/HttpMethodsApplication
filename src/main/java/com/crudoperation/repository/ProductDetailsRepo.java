package com.crudoperation.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.crudoperation.entity.ProductDetailSave;


public interface ProductDetailsRepo extends JpaRepository<ProductDetailSave, Integer>{

	

//	@Modifying
//    @Query(value = "insert into product_tbl_details  VALUES (:id,:name,:quantity)", nativeQuery = true)
//    @Transactional
//    public void saveAll(@Param("id")int id,@Param("name")String name,@Param("quantity") int quantity);
}
