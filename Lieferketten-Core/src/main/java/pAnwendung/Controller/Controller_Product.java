package pAnwendung.Controller;

import pAnwendung.Entitäten.Product;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import pAnwendung.Services.Service_Interface;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author maxim
 */
@RestController
@RequestMapping("/products")
public class Controller_Product {
    
    private final Service_Interface service_interface;

    public Controller_Product(Service_Interface service_interface) {
        this.service_interface = service_interface;
    }
    
    @GetMapping("/{requestedId}")
    private ResponseEntity<Product> find_By_Id(@PathVariable Long requestedId) {
        Product produkt = service_interface.find_By_Id_Product(requestedId);
        if (produkt != null) {
            return ResponseEntity.ok(produkt);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
     @GetMapping("")
    private ResponseEntity<Iterable<Product>> get_All() {
        Iterable<Product>Products=service_interface.get_All_Product();
        if (Products.iterator().hasNext()) {
            return ResponseEntity.ok(Products);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping
    private ResponseEntity<Void> create_Product(@RequestBody Product new_product, UriComponentsBuilder ucb) {
        Long id = service_interface.create_Product_Product(new_product);
        URI location_of_new_product= ucb
                .path("products/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location_of_new_product).build();
    }
    
     @DeleteMapping("/{requestedId}")
    private ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {
               
        if (service_interface.delete_By_Id_Product(requestedId)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
