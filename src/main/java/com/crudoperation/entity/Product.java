package com.crudoperation.entity;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.validation.annotation.Validated;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



/*@Data*/
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Validated
@Builder
@Setter
@Getter
@Table(name = "product_tbl")
public class Product {
    @Id
    private Integer id;
    private String name;
    
    private Integer quantity;
    
    private double price;
    @CreationTimestamp
    private LocalDateTime date_created;
//    @SequenceGenerator(
//	        name = "product_plan_seq",
//	        sequenceName = "product_plan_seq",
//	        allocationSize = 1
//	    )
//	    @GeneratedValue(
//	        strategy = GenerationType.SEQUENCE,
//	        generator = "product_plan_seq"
//	        
//	    )
    private int product_plan;	
    
}
