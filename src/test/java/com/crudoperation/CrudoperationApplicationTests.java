package com.crudoperation;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.crudoperation.repository.ProductRepository;

@SpringBootTest
class CrudoperationApplicationTests {
	@Autowired
	private ProductRepository productrepo;

	@Test
	void contextLoads() {
	}
//check repo interface details which class 
	@Test
	public void Repotest() {
        String name = productrepo.getClass().getName();
        String packageName = productrepo.getClass().getPackageName();
        System.out.println(name);
        System.out.println(packageName);
	}
}
