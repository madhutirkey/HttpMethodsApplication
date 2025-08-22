package com.crudoperation.payloads;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
//@Validated
public class ProductDto {
	
	private int id;
	//@NotEmpty
	//@Size(min=4,message="username must be four characters")
	private String name;
    private int quantity;
    private double price;
    //private String product_plan;
	
    
}
