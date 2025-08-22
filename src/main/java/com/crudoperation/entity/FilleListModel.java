package com.crudoperation.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FilleListModel {
	private String product_plan;

	public String getProduct_plan() {
		return product_plan;
	}

	public void setProduct_plan(String product_plan) {
		this.product_plan = product_plan;
	}
	
     
}
