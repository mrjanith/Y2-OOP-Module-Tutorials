package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;


   @GetMapping("/product")
    public List<Product> getAllProducts(){
       return productService.getAllProducts();
   }

   @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable Long id){
       return productService.getProductById(id).orElse(null);

   }


   @PostMapping("/product")
    public Product addProducts(@RequestBody Product product){
       return productService.addProduct(product);

   }

    @DeleteMapping("/product/{id}")
    public void deleteProduct(@PathVariable Long id){
       productService.deleteProduct(id);
    }

    @GetMapping("/product/search")
    public List<Product> findByName(@RequestParam String Name){
       return productService.findByName(Name);
    }




}