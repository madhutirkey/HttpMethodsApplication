package com.crudoperation.assembler;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.crudoperation.entity.Product;
import com.crudoperation.payloads.ProductDto;
import com.crudoperation.payloads.ProductListDto;

@Component
public class PostDataList {
	public Product dtoToProductAssemb(ProductDto productDto) {
		ModelMapper modelMapper=new ModelMapper();
		Product pro = modelMapper.map(productDto, Product.class);
        return pro;
	}

	public ProductListDto productToDtoAssemb(Product product) {
		ModelMapper modelMapper=new ModelMapper();
		ProductListDto pro = modelMapper.map(product, ProductListDto.class);
		return pro;
	}

}
