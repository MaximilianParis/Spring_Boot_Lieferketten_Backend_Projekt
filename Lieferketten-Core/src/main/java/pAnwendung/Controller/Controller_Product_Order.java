/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Controller;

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
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Services.Service_Interface;


/**
 *
 * @author maxim
 */
@RestController
@RequestMapping("/product_orders")
public class Controller_Product_Order {

    public record OrderRequestDto(Long client_number, Long ordered_product_number) {

    }

    private final Service_Interface service_interface;

    public Controller_Product_Order(Service_Interface service_interface) {
        this.service_interface = service_interface;

    }

    @GetMapping("/{requestedId}")
    private ResponseEntity<Product_Order> find_By_Id(@PathVariable Long requestedId) {
        Product_Order product_order = service_interface.find_By_Id_Product_Order(requestedId);
        if (product_order != null) {
            return ResponseEntity.ok(product_order);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("")
    private ResponseEntity<Iterable<Product_Order>> get_All() {
        Iterable<Product_Order> Product_Orders = service_interface.get_All_Product_Order();
        if (Product_Orders.iterator().hasNext()) {
            return ResponseEntity.ok(Product_Orders);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping
    private ResponseEntity<Void> create_Product_Order(@RequestBody OrderRequestDto new_order_request_dto, UriComponentsBuilder ucb) {
        Long id = service_interface.create_Product_Order_Product_Order(new_order_request_dto);

        if (id != null) {

            URI location_of_new_product = ucb
                    .path("product_orders/{id}")
                    .buildAndExpand(id)
                    .toUri();
            return ResponseEntity.created(location_of_new_product).build();
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @DeleteMapping("/{requestedId}")
    private ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Product_Order(requestedId)) {

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
