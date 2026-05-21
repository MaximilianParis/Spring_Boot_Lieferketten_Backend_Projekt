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
import pAnwendung.Entitäten.Customer;
import pAnwendung.Services.Service_Interface;

/**
 *
 * @author maxim
 */
@RestController
@RequestMapping("/customers")
public class Controller_Customer {

    public record CustomerRequestDto(String name, Long Pickup_Station_number) {

    }

    private final Service_Interface service_interface;

    public Controller_Customer(Service_Interface service_interface) {
        this.service_interface = service_interface;

    }

    @GetMapping("/{requestedId}")
    private ResponseEntity<Customer> find_By_Id(@PathVariable Long requestedId) {
        Customer customer = service_interface.find_By_Id_Customer(requestedId);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("")
    private ResponseEntity<Iterable<Customer>> get_All() {
        Iterable<Customer> Customers = service_interface.get_All_Customer();
        if (Customers.iterator().hasNext()) {
            return ResponseEntity.ok(Customers);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping
    private ResponseEntity<Void> create_Customer(@RequestBody CustomerRequestDto new_customer_dto, UriComponentsBuilder ucb) {
        Long id = service_interface.create_Customer_Customer(new_customer_dto);

        if (id != null) {
            URI location_of_new_product = ucb
                    .path("customers/{id}")
                    .buildAndExpand(id)
                    .toUri();
            return ResponseEntity.created(location_of_new_product).build();
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @DeleteMapping("/{requestedId}")
    private ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Customer(requestedId)) {

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
