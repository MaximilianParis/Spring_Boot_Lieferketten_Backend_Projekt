/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import org.springframework.stereotype.Service;
import pAnwendung.Controller.Controller_Customer.CustomerRequestDto;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Pickup_Station_Repository;

/**
 *
 * @author maxim
 */
@Service
public class Service_Customer {

    private final Customer_Repository customer_repository;

    private final Pickup_Station_Repository pickup_station_repository;

    public Service_Customer(Customer_Repository customer_repository, Pickup_Station_Repository pickup_station_repository) {
        this.customer_repository = customer_repository;
        this.pickup_station_repository = pickup_station_repository;
    }

    public Customer find_By_Id(Long requestedId) {
        Customer customer = customer_repository
                .findById(requestedId)
                .orElse(null);
        return customer;
    }

    public Iterable<Customer> get_All() {
        Iterable<Customer> Customers = customer_repository.findAll();
        return Customers;
    }

    public Long create_Customer(CustomerRequestDto new_customer_dto) {
        Pickup_Station pickup_station = pickup_station_repository
                .findById(new_customer_dto.Pickup_Station_number())
                .orElse(null);

        if (pickup_station != null) {

            Customer saved_customer = customer_repository.save(new Customer(new_customer_dto.name(), pickup_station));

            return saved_customer.getCustomer_number();
        } else {
            return null;
        }

    }

    public boolean delete_By_Id(Long requestedId) {

        if (customer_repository.existsById(requestedId)) {
            customer_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }
}
