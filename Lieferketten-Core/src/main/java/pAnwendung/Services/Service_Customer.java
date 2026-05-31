/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import java.util.ArrayList;
import org.springframework.stereotype.Service;
import pAnwendung.Controller.Controller_Customer.CustomerRequestDto;
import pAnwendung.Controller.Controller_Customer.CustomerResponseDto;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Pickup_Station_Repository;

/**
 * Dieser Service verwaltet die Geschäftslogik für die Kunden.
 * Er bietet CRUD-Operationen und verknüpft Kunden bei der Erstellung 
 * mit einer zugewiesenen Abholstation.
 *
 * @author maxim
 * 
 */
@Service
public class Service_Customer {

    /** Repository für den Datenbankzugriff auf die Kundendaten. */
    private final Customer_Repository customer_repository;

    /** Repository für den Datenbankzugriff auf die Abholstationen. */
    private final Pickup_Station_Repository pickup_station_repository;

    /**
     * Konstruktor für die DI (Dependency Injection) der benötigten Repositories.
     *
     * @param customer_repository das Repository für Kunden
     * @param pickup_station_repository das Repository für Abholstationen
     */
    public Service_Customer(Customer_Repository customer_repository, Pickup_Station_Repository pickup_station_repository) {
        this.customer_repository = customer_repository;
        this.pickup_station_repository = pickup_station_repository;
    }

    /**
     * Sucht einen Kunden anhand seiner eindeutigen ID.
     *
     * @param requestedId die ID des gesuchten Kunden
     * @return der gefundene Kunde, oder {@code null} falls kein Eintrag existiert
     */
    public Customer find_By_Id(Long requestedId) {
        Customer customer = customer_repository
                .findById(requestedId)
                .orElse(null);
        return customer;
    }

    /**
     * Ruft alle im System registrierten Kunden ab.
     * wandelt Kundenobjekte in Dtos um, insbesondere die Auftragsliste.
     * Ansonsten entsteht ein undenldicher Referenzzyklus zwischen Kunde und Auftrag.
     * @return eine Liste aller Kunden als Iterable
     */
    public Iterable<CustomerResponseDto> get_All() {
        Iterable<Customer> Customers = customer_repository.findAll();
        ArrayList<CustomerResponseDto> Dto_Transformed_Customers=new ArrayList();
        
        for(Customer customer:Customers){
            Long customer_number=customer.getCustomer_number();
            String name=customer.getName();
            Long pickup_station_number=customer.getOrder_pickup_station().getStation_number();
            ArrayList<Long> Orders=new ArrayList();
            
            for(Product_Order order:customer.getOrder_list()){
                Orders.add(order.getOrder_number());
            }
            
            CustomerResponseDto transformed_customer= new CustomerResponseDto(customer_number,name,pickup_station_number,Orders);
            Dto_Transformed_Customers.add(transformed_customer);
        }
        
        
        return Dto_Transformed_Customers;
    }

    /**
     * Erstellt einen neuen Kunden im System, sofern die im DTO angegebene 
     * Abholstation existiert.
     *
     * @param new_customer_dto das Datentransferobjekt mit dem Namen und der Stationsnummer
     * @return die generierte Kundennummer (ID) des neuen Kunden, oder {@code null} falls die Station nicht existiert
     */
    public Long create_Customer(CustomerRequestDto new_customer_dto) {
        Pickup_Station pickup_station = pickup_station_repository
                .findById(new_customer_dto.pickup_station_number())
                .orElse(null);

        if (pickup_station != null) {

            Customer saved_customer = customer_repository.save(new Customer(new_customer_dto.name(), pickup_station));

            return saved_customer.getCustomer_number();
        } else {
            return null;
        }
    }

    /**
     * Löscht einen Kunden anhand seiner ID, sofern er existiert.
     *
     * @param requestedId die ID des zu löschenden Kunden
     * @return {@code true}, wenn der Kunde gelöscht wurde; {@code false}, wenn er nicht existierte
     */
    public boolean delete_By_Id(Long requestedId) {

        if (customer_repository.existsById(requestedId)) {
            customer_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }
}
