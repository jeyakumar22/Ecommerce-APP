package com.JK.EcomerceApp.Controller;

import com.JK.EcomerceApp.Model.Product;
import com.JK.EcomerceApp.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app")
public class ProductController {
    @Autowired
    private ProductService service;
    @RequestMapping("/")
    public String hello(){
        return "helloworld";
    }
    @RequestMapping("/product")
    public ResponseEntity<List<Product>>  getAllProduct(){

        return new ResponseEntity<>(service.getAllProduct(), HttpStatusCode.valueOf(200)) ;
    }
    @RequestMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){
        Product p =  service.getProduct(id);
        if(p!=null) return new ResponseEntity<>(p, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestBody Product prd){
        System.out.println("add");
        try{
            Product p = service.addProduct(prd);
            return new ResponseEntity<>(p,HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }@PutMapping("/product")
    public ResponseEntity<?> updateProduct(@RequestBody Product prd){
        System.out.println("add");
        try{
            Product p = service.updateProduct(prd);
            return new ResponseEntity<>(p,HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        Product p =  service.getProduct(id);
        if(p!=null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else
            return new ResponseEntity<>("Product Not Found",HttpStatus.NOT_FOUND);
    }
}
