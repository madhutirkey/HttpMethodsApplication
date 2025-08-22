package com.crudoperation.service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.crudoperation.assembler.PostDataList;
import com.crudoperation.entity.Product;
import com.crudoperation.exception.ResourceNotFoundException;
import com.crudoperation.payloads.ProductDto;
import com.crudoperation.payloads.ProductDtoFinal;
import com.crudoperation.payloads.ProductListDto;
import com.crudoperation.repository.ProductDetailsRepo;
import com.crudoperation.repository.ProductRepository;

import reactor.core.publisher.Flux;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productrepo;
	
	@Autowired
	private PostDataList postdatalist;

	@Autowired
	private ProductDetailsRepo prodetailsrepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	  private WebClient.Builder webClient;

	public ProductDtoFinal saveProduct(ProductDtoFinal productdto) {
		Product dtoToProduct = dtoToProduct(productdto);
		Product saveProductDetails = productrepo.save(dtoToProduct);
		return this.productToDto(saveProductDetails);
	}
	public Product dtoToProduct(ProductDtoFinal productdto) {
		Product pro = this.modelMapper.map(productdto, Product.class);
//		pro.setId(productdto.getId());
//		pro.setName(productdto.getName());
//		pro.setPrice(productdto.getPrice());
//		pro.setQuantity(productdto.getQuantity());
//		pro.setProduct_plan(productdto.getProduct_plan());
		return pro;
	}

	public ProductDtoFinal productToDto(Product product) {
		ProductDtoFinal pro = this.modelMapper.map(product, ProductDtoFinal.class);
//		pro.setId(product.getId());
//		pro.setName(product.getName());
//		pro.setPrice(product.getPrice());
//		pro.setQuantity(product.getQuantity());
//		pro.setProduct_plan(product.getProduct_plan());
		return pro;
	}

	public List<Product> saveProductList(List<Product> product) {
		       
		return productrepo.saveAll(product);
		
		
	}
	
	public List<Product> getProductList(){
		return productrepo.findAll();
	}

	public List<ProductDtoFinal> getProductListWithRecordsCount() {
             
		List<Product> products = this.productrepo.findAll();
		List<ProductDtoFinal> collect = products.stream().map(product->this.productToDto(product)).collect(Collectors.toList());
	    return collect;
	}
//	public static List<FileListModel> entryToDto(List<Product> configlist){
//		//convert List to array
//		List<String> fileplannm=configlist.stream().map(Product::getProduct_plan).collect(Collectors.toList());
//		String[] array = fileplannm.stream().toArray(String[]::new);
//		for(String values:array) {
//			String dotValues=values.split("\\.")[3];
//			System.out.println(dotValues);
//		}
//	}

//	public Product getProductById(Integer id) {
//
//		//return productrepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product","Id",id));
//	   return productrepo.findById(id).get();
//	}

	public ProductDto getProductByName(Integer id) {

		Product pr=productrepo.findById(id).orElseThrow();
		return ProductDto.builder().id(pr.getId()).name(pr.getName()).price(pr.getPrice()).quantity(pr.getQuantity()).build();
	}

//	public String deleteProduct(int id) {
//
//		productrepo.deleteById(id);
//		return "product removed" + id;
//	}

//	public ProductDtoFinal updateProductAll(ProductDtoFinal productdto,int id) {
//
//		Product existingproduct = this.productrepo.findById(productdto.getId())
//				.orElseThrow(() -> new ResourceNotFoundException("Product","Id",id));
//		existingproduct.setName(productdto.getName());
//		existingproduct.setPrice(productdto.getPrice());
//		//existingproduct.setQuantity(productdto.getQuantity());
//		Product save = productrepo.save(existingproduct);
//		ProductDtoFinal productToDto = this.productToDto(save);
//		return productToDto;
//	}

//	@Transactional
//	public void updateProductAllByQuery(Integer id,ProductDto productdto) {
//               
//		 productrepo.updateProductName(id,productdto.getName());
//		}
	
	@Transactional
	public Product updateProductname(Integer id,ProductDto productdto) {
            Product find = productrepo.findById(id).orElseThrow();
            
		//Product updateProductName = productrepo.updateProductName(find.getId(),find.getName());
		find.setName(productdto.getName());
            return productrepo.save(find);
		 
		
	}

	public List<Product> findAllaccordingtoinput(String name, int quantity) {

		return productrepo.findallaccordingtoinput(name, quantity);

	}

	public List<Product> findAllbyusingname(String name, List<Integer> quantity) {
		return productrepo.getlistusingname(name, quantity);
	}

	public ProductDtoFinal saveProductDetails(ProductDtoFinal productdto) {
		/**
		 * //took name and quantity from different table and saved in another table
		 * Product prodetails = productrepo.save(product);
		 * prodetailsrepo.saveAll(prodetails.getId(),prodetails.getName(),prodetails.getQuantity());
		 * return prodetails;
		 */
		Product dtoToProduct = this.dtoToProduct(productdto);
		Product saveProductDetails = productrepo.save(dtoToProduct);
		return this.productToDto(saveProductDetails);

	}

	public List<Product> finddatabetweenstartndend(LocalDateTime startdate, LocalDateTime enddate) {
		return productrepo.findbyDateCreatedBetween(startdate, enddate);
	}

	public List<Product> findProductWithSorting(String name) {

		return productrepo.findAll(Sort.by(Sort.Direction.ASC, name));
	}

	public Page<Product> ProductsWithPagination(int offset, int pagesize) {

		Page<Product> products = productrepo.findAll(PageRequest.of(offset, pagesize));
		return products;
	}

	public Page<Product> ProductsWithPaginationandsorting(int offset, int pagesize, String name) {

		// lif.split("\\.")[3].replaceFirst(String.valueOf(str.charAt(0)),"");
		Page<Product> products = productrepo.findAll(PageRequest.of(offset, pagesize).withSort(Sort.by(name)));
		return products;
	}

	public String getsinglechar() {

		// str.split("\\.")[3].replaceFirst(String.valueOf(str.charAt(0)),"");//'l' will
		// replace with ""
		return "";

	}

	/**
	 * fetching fields
	 */

	
	public Product saveProductRequest(Product productModel) {
		return productrepo.save(productModel);
	}
	
	public Product getPrductResponse(int id) {
		
		return productrepo.responseFile(id);
	}
	
	public ProductListDto postFileList(ProductDto productDto) {
		Product proc=postdatalist.dtoToProductAssemb(productDto);
		proc.setProduct_plan(return_number());
		Product save1=productrepo.save(proc);
		return postdatalist.productToDtoAssemb(save1);
	}
	
//	public int increamentdummy(int count) {
//		
//		return count++;
//		//return a=a+1;
//	}
	 public  static int i =50 ;
	    public int return_number()
	    {
	        i++;
	        return i;   
	    }
	    
//	    public Long getNextExternalId() {
//	        Object em;
//			BigDecimal seq =
//	            (BigDecimal)((List)((Object) em).createNativeQuery("select col_msd_external_id_seq.nextval from dual").getResultList()).get(0);
//	        return seq.longValue();
//	    }
	    
	   
	    public Product getEmployeeotherapi(Integer id) {
	    	Product response =connect(id).blockFirst();
	    	return response;
	    }
	    
	    public Flux<Product> connect(Integer id){
	    	String url="http://localhost:8080/getproductbyid/"+id;
	    	WebClient webClient =WebClient.create(url);
	    	HttpHeaders header =new HttpHeaders();
	    	header.setContentType(MediaType.APPLICATION_JSON);
	    	header.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
	//    	header.add("id","72");
//	    	header.add("name","Madhu");
//	    	header.add("price","18000");
//	    	header.add("quantity","5");
	    	//return webClient.get().headers(httpHeaders->httpHeaders.addAll(header)).retrieve().bodyToFlux(Product.class);
	    	return webClient.get().retrieve().bodyToFlux(Product.class);
	    }
	    
	    
	    public ProductDto fetchRecord(Integer id) {
	    ProductDto record = webClient.build()
                .get()
                .uri("http://localhost:8080/getproductbyid/{Id}", id)
                .retrieve()
                .bodyToMono(ProductDto.class)
                .block();

        return record;
    }
	    
	    

}
