package com.crudoperation.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.crudoperation.entity.Product;
import com.crudoperation.payloads.ApiResponse;
import com.crudoperation.payloads.ProductDto;
import com.crudoperation.payloads.ProductDtoFinal;
import com.crudoperation.payloads.ProductListDto;
import com.crudoperation.service.ProductService;


@RestController
@Validated
public class ProductController {
	
	  @Autowired
      private ProductService productservice;
	  
	  @Autowired
	  private WebClient.Builder webClient;
	  
//	  @Autowired
//	  private ErrorDetails err;
	  
	  //sending data to the template
	 /* @RequestMapping(value="/home",method=RequestMethod.GET)
	  public String testpage(Model model) {
		     Product product=new Product();
		     //model.addAttribute(product.getName());
		     //model.addAttribute(product.getId());
		     //model.addAttribute(product.getQuantity());
		     model.addAttribute("product",product);
		     return "product";
	  }*/
	  
	  
	  @RequestMapping(value="/addproduct",method=RequestMethod.POST)
	  private ProductDtoFinal addProductCont(@Valid @RequestBody ProductDtoFinal productdto) {
		     return productservice.saveProduct(productdto);
	  }
	  @RequestMapping(value="/addproducts",method=RequestMethod.POST)
	  public List<Product> addProducts(@RequestBody List<Product> products) {
		     //System.out.println("Yo..");
		     return productservice.saveProductList(products);
	  }
	  
		
	@RequestMapping(value="/getproducts",method=RequestMethod.GET) 
	 public List<Product> getProducts() { 
		return productservice.getProductList(); 
		}
		 
	  
	  /***** get Products with record count(how many records in list) ******/ 
	   @RequestMapping(value="/getproductsWithRecordCount",method=RequestMethod.GET)
	  public ApiResponse<List<ProductDtoFinal>> getProductsWithRecordcount() {
		  
		     List<ProductDtoFinal> productList = productservice.getProductListWithRecordsCount();
		     return new ApiResponse<List<ProductDtoFinal>>(productList.size(),productList);
	  }
	   
	  //practice
	  @RequestMapping(value="/getallrecordsacctoinput/{name}/{quantity}")
	  public List<Product> getallProductAcctoinputnew(@PathVariable("name") String name,@PathVariable("quantity") int quantity){
		  return productservice.findAllaccordingtoinput(name,quantity);
	  }
	  	  
	  @RequestMapping(value="/getproductbyid/{Id}",method=RequestMethod.GET)
	  public ProductDto getProductByName(@PathVariable("Id") Integer id) {
		     return productservice.getProductByName(id);
	  }
	  
//	  @RequestMapping(value="/deleteproduct/{id}",method=RequestMethod.DELETE)
//	  public String deleteProductById(@PathVariable("id") int id) {
//		     return productservice.deleteProduct(id);
//	  }
//  
//	  //by using update query
//	  @RequestMapping(value="/updateproductsByQuery/{id}",method=RequestMethod.PUT)
//	  public void updateProducts(@PathVariable("id") int id,@RequestBody ProductDto productdto) {
//		     productservice.updateProductAllByQuery(id,productdto);
//	  }
//	  
//
//	  @RequestMapping(value="/updateproducts/{id}",method=RequestMethod.PUT)
//	  public ProductDtoFinal updateProducts(@RequestBody ProductDtoFinal productdto,@PathVariable("id") int id) {
//		     return productservice.updateProductAll(productdto,id);
//	  }
	  
	  @RequestMapping(value="/updateproduct/{id}",method=RequestMethod.PUT)
	  public ResponseEntity<Product> UpdateProductByName(@PathVariable("id") Integer id,@RequestBody ProductDto productdto) {
		     return new ResponseEntity<>(productservice.updateProductname(id,productdto),HttpStatus.OK);
	  }
	  
	  @RequestMapping(value="/getallrecordbyusingname/{name}/{quantity}",method=RequestMethod.GET)
	  public ResponseEntity<List<Product>> GetAllRecordsbyusingname(@PathVariable("name") String name,@PathVariable(value="quantity") List<Integer> quantity) {
		  return new ResponseEntity<List<Product>>(productservice.findAllbyusingname(name,quantity),HttpStatus.OK);
	  }
	  @RequestMapping(value="/saveproductdetail",method=RequestMethod.POST)
	  public HttpStatus saveProductDetail(@RequestBody ProductDtoFinal productdto) {
		     productservice.saveProductDetails(productdto);
		     return HttpStatus.OK;
	  }
	  @RequestMapping(value="/getstartdateandenddaterecords")
	  public List<Product> getallProductAcctoinputnew(@RequestParam("dateCreated") LocalDateTime startdate,@RequestParam("dateCreated") LocalDateTime enddate){
		  return productservice.finddatabetweenstartndend(startdate,enddate);
	  }
	  //pagination
	  //postman only pass get.../name
	  
	  
	  
	  @RequestMapping(value="/getpaginatedrecords/{name}")
	  public ResponseEntity<List<Product>> getpaginatedrecords(@PathVariable("name") String name){
		  //List<Product> allProducts = productservice.findProductWithSorting(name);
		  return new ResponseEntity<List<Product>>(productservice.findProductWithSorting(name),HttpStatus.OK);
		  //return new APIResponse<>(allProducts.size(),allProducts);
		  
	  }
	  
	  @RequestMapping(value="/pagination/{offset}/{pagesize}")
	  public ResponseEntity<Page<Product>> getProductsWithPagination(@PathVariable("offset") int offset,@PathVariable("pagesize") int pagesize){
		  return new ResponseEntity<Page<Product>>(productservice.ProductsWithPagination(offset,pagesize),HttpStatus.OK);
	  }
	  
	  @RequestMapping(value="/paginationandsort/{offset}/{pagesize}/{name}")
	  public ResponseEntity<Page<Product>> getProductsWithPaginationandSort(@PathVariable("offset") int offset,@PathVariable("pagesize") int pagesize,@PathVariable("name") String name){
		  return new ResponseEntity<Page<Product>>(productservice.ProductsWithPaginationandsorting(offset,pagesize,name),HttpStatus.OK);
	  }
	  
//	  @PostMapping(path = "/eoffice/receipt/send")
//		public ResponseEntity<Product> sendFile(@RequestBody Product productModel){
//		     productservice.saveProductRequest(productModel);
//		     //int id = productModel.getId();
//		    
//			return new ResponseEntity<Product>(productservice.getPrductResponse(productModel.getId()), HttpStatus.CREATED);
//		}
	  
	  //important link postmapping request with the help of modelcalss
	  @PostMapping(path = "/send/request/get/response")
		public ResponseEntity<ProductListDto> sendRequest(@RequestBody ProductDto productDto){
		    
			return new ResponseEntity<ProductListDto>(productservice.postFileList(productDto), HttpStatus.CREATED);
		}
	  
	  
	  
	  
	  @RequestMapping(value="/getotherapidetails/{id}",method=RequestMethod.GET)
	  public Product getotherApiDetails(@PathVariable("id") Integer id) {
		     return productservice.getEmployeeotherapi(id);
	  }
	  
	   

	    @GetMapping("/api/first")
	    @ResponseBody
	    public String getDataFromFirstEndpoint() {
	        // Simulate getting data from the first endpoint
	        return "Data from the first endpoint";
	    }

	    @GetMapping("/api/second")
	    @ResponseBody
	    public String getDataFromSecondEndpoint() {
	        // Simulate getting data from the second endpoint
	        return "Data from the second endpoint";
	    }
	  
	  @GetMapping("/processData")
	    @ResponseBody
	    public String processData() {
	        // Make requests to the two endpoints within the same server using WebClient
		 
		  String resultFromFirstEndpoint = webClient.build()
	                .get()
	                .uri("http://localhost:8080/api/first")
	                .retrieve()
	                .bodyToMono(String.class)
	                .block();

		  String resultFromSecondEndpoint = webClient.build()
	                .get()
	                .uri("http://localhost:8080/api/second")
	                .retrieve()
	                .bodyToMono(String.class)
	                .block();
		  
		  

	        // Process the data or perform any other actions
	        return "Processed Data: " + resultFromFirstEndpoint + " and " + resultFromSecondEndpoint;
	  
	  }	 
	  
	  @GetMapping("/fetchRecord")
	    @ResponseBody
	    public ProductDto fetchRecord(@RequestParam Integer id) {
	        return productservice.fetchRecord(id);
	    }
		  
	/************************* using Optional Microservice in same server *****************/  
//	  @GetMapping("/fetchRecord")
//	    @ResponseBody
//	    public Optional<Product> fetchRecord(@RequestParam String recordId) {
//	        // Make a request to another service to fetch a single record by ID
//	        Product record = webClient.build()
//	                .get()
//	                .uri("http://other-service/api/record/{id}", recordId)
//	                .retrieve()
//	                .bodyToMono(Product.class)
//	                .block();
//
//	        return Optional.ofNullable(record);
//	    }
}
