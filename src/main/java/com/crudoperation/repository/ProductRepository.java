package com.crudoperation.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.crudoperation.annotation.RepositoryInfo;
import com.crudoperation.entity.Product;
import com.crudoperation.payloads.ProductDto;

//@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
	@RepositoryInfo
	@Query("from Product where name=:name")
	public Product findByName(@Param("name") String name );
	
//	@Modifying
//	@Query("update Product_tbl set name=:name where id=:id")
//	public void updateProductName(@Param("id") Integer id,@Param("name") String name);
	
	@RepositoryInfo
	@Query("from Product where name=:name and quantity=:quantity")
	public List<Product> findallaccordingtoinput(@Param("name") String name,@Param("quantity") int quantity);
	
	@RepositoryInfo
	@Query("select name,price,quantity from Product where quantity in ?2 and name=?1")
	public List<Product> getlistusingname(String name, List<Integer> quantity);
	
	@RepositoryInfo
	@Query("from Product where dateCreated between ?1 and ?2")
	public List<Product> findbyDateCreatedBetween(LocalDateTime startdate,LocalDateTime enddate);
	
	@RepositoryInfo
	@Query("select name,price,quantity from Product where id=?1")
	public Product responseFile(int id );
}

