package com.crudoperation.payloads;

import java.time.LocalDateTime;

import javax.persistence.Id;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import org.springframework.validation.annotation.Validated;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Validated
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductDtoFinal {
	
	
	private int id;
	//@NotEmpty
	//@Size(min=4,message="username must be four characters")
	private String name;
    private int quantity;
    private double price;
	private LocalDateTime dateCreated;
    private int product_plan;
	
}
