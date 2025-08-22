package com.crudoperation.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.math.BigInteger;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.crudoperation.assembler.PostDataList;
import com.crudoperation.entity.Product;
import com.crudoperation.payloads.ProductDtoFinal;
import com.crudoperation.repository.ProductDetailsRepo;
import com.crudoperation.repository.ProductRepository;


@SpringBootTest
public class ProductServiceTest {
    
	@Mock
	private ProductRepository productrepo;
	

	@Mock
	private ProductDetailsRepo prodetailsrepo;
	
	@Mock
	private ModelMapper modelMapper;
	
	@InjectMocks
	private ProductService productService= new  ProductService();
	
	
	@Test
	void saveProductTest() {
		LocalDateTime creationdate=LocalDateTime.now();
		//Mockito.when(productService.dtoToProduct(productFinal())).thenReturn(new Product());
		//Product productdto= productService.dtoToProduct(productFinal());
		Product productDto = productService.dtoToProduct(productFinal());
	
		//Product response=productService.dtoToProduct(productFinal());
		Mockito.when(productrepo.save(productDto)).thenReturn(Product.builder()
				.id(1).name("Puma").quantity(100)
				.price(2000).date_created(creationdate).product_plan(101).build());
		//when(productService.productToDto(any(Product.class).thenReturn(Product.builder().build());
		ProductDtoFinal finalresponse=productService.saveProduct(productFinal());
		Assertions.assertNotNull(finalresponse);
		// assertEquals(productEntity.getId(), response.getId());
	}
	
	
	@Test
	void dtoToProductTest() {
		LocalDateTime creationTime = LocalDateTime.now();
		Mockito.when(modelMapper.map(any(),any())).thenReturn(Product.builder().id(1).name("Puma").quantity(100)
				.price(2000).date_created(creationTime).product_plan(101).build());
		Product response=productService.dtoToProduct(productFinal());
		Assertions.assertNotNull(response);
	}
	
	
	@Test
	void productToDtoTest() {
		LocalDateTime creationdate=LocalDateTime.now();
		Mockito.when(modelMapper.map(any(), any())).thenReturn(productFinal());
		ProductDtoFinal Response=productService.productToDto(Product.builder().id(1).name("Puma").quantity(100)
				.price(2000).date_created(creationdate).product_plan(101).build()); 
		Assertions.assertNotNull(Response);
		
	}
	private ProductDtoFinal productFinal() {
		LocalDateTime creationTime = LocalDateTime.now();
		return ProductDtoFinal.builder().id(1).name("Puma").quantity(100).price(2000).dateCreated(creationTime).product_plan(101).build();
	}
}
