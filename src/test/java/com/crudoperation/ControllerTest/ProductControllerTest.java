package com.crudoperation.ControllerTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import com.crudoperation.controller.ProductController;
import com.crudoperation.entity.Product;
import com.crudoperation.payloads.ApiResponse;
import com.crudoperation.payloads.ProductDtoFinal;
import com.crudoperation.service.ProductService;

@SpringBootTest
public class ProductControllerTest {
	
	@MockBean
    private ProductService productservice;
	
	@InjectMocks
	private ProductController productController=new ProductController();
	
	//this is for private method 
	@Test
	void postDetails() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
		
		ReflectionTestUtils.setField(productController, "productservice", productservice);
		Method method=ProductController.class.getDeclaredMethod("addProductCont",ProductDtoFinal.class);
		method.setAccessible(true);
		Mockito.when(productservice.saveProduct(any())).thenReturn(productFinal());
		//ProductDtoFinal response=productController.addProductCont(productFinal());
		ProductDtoFinal response = (ProductDtoFinal)method.invoke(productController, productFinal());
		Assertions.assertNotNull(response);
		
	}
	
	private ProductDtoFinal productFinal() {
		LocalDateTime creationTime = LocalDateTime.now();
		return ProductDtoFinal.builder().id(1).name("Puma").quantity(10).price(1000).dateCreated(creationTime).product_plan(101).build();
	}
	
	@Test
	void addProductsTest() {
		ReflectionTestUtils.setField(productController,"productservice", productservice);
		Mockito.when(productservice.saveProductList(anyList())).thenReturn(productListdetail());
		List<Product> response=productController.addProducts(productListdetail());
		Assertions.assertNotNull(response);
	}
	
	private List<Product> productListdetail(){
		LocalDateTime creationdate=LocalDateTime.now();
		return List.of(Product.builder().id(1).name("Puma").quantity(100)
				.price(2000).date_created(creationdate).product_plan(101).build());
		
		
	}
	
	@Test
	void getProductsTest() {
		ReflectionTestUtils.setField(productController,"productservice", productservice);
		Mockito.when(productservice.getProductList()).thenReturn(productListdetail());
		List<Product> response=productController.getProducts();
		Assertions.assertNotNull(response);
		
	}
	
	@Test
	void getProductsWithRecordcount() {
		ReflectionTestUtils.setField(productController,"productservice", productservice);
		Mockito.when(productservice.getProductListWithRecordsCount()).thenReturn(List.of(productFinal()));
		ApiResponse<List<ProductDtoFinal>> response=productController.getProductsWithRecordcount();
		Assertions.assertNotNull(response);
	}
	
	@Test
	void getAllRecordsByUsingName() {
		ReflectionTestUtils.setField(productController,"productservice", productservice);
		Mockito.when(productservice.findAllbyusingname(any(),anyList())).thenReturn(productListdetail());
		ResponseEntity<List<Product>> response = productController.GetAllRecordsbyusingname("puma", List.of(200,300));
		Assertions.assertNotNull(response);
	}
	
	
		
	
	
	
	

}
