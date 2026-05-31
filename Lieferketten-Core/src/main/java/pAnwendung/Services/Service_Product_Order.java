/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;


import org.springframework.stereotype.Service;
import pAnwendung.Controller.Controller_Product_Order.OrderRequestDto;
import pAnwendung.Controller.Controller_Product_Order.OrderResponseDto;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Product;
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Product_Order_Repository;
import pAnwendung.Repositorys.Product_Repository;

/**
 * Dieser Service verwaltet die Geschäftslogik für Produktbestellungen.
 * Er verknüpft Kunden mit den bestellten Produkten und aktualisiert die entsprechenden Relationen.
 *
 * @author maxim
 */
@Service
public class Service_Product_Order {

    /** Repository für den Datenbankzugriff auf die Produktdaten. */
    private final Product_Repository product_repository;

    /** Repository für den Datenbankzugriff auf die Kundendaten. */
    private final Customer_Repository customer_repository;

    /** Repository für den Datenbankzugriff auf die Bestelldaten. */
    private final Product_Order_Repository product_order_repository;

    /**
     * Konstruktor für die DI (Dependency Injection) der benötigten Repositories.
     *
     * @param customer_repository das Repository für Kunden
     * @param product_order_repository das Repository für Bestellungen
     * @param product_repository das Repository für Produkte
     */
    public Service_Product_Order(Customer_Repository customer_repository, Product_Order_Repository product_order_repository, Product_Repository product_repository) {
        this.customer_repository = customer_repository;
        this.product_order_repository = product_order_repository;
        this.product_repository = product_repository;
    }

    /**
     * Sucht eine Bestellung anhand ihrer eindeutigen ID.
     *
     * @param requestedId die ID der gesuchten Bestellung
     * @return die gefundene Bestellung, oder {@code null} falls kein Eintrag existiert
     */
    public Product_Order find_By_Id(Long requestedId) {
        Product_Order product_order = product_order_repository
                .findById(requestedId)
                .orElse(null);
        return product_order;
    }

    /**
     * Ruft alle im System registrierten Bestellungen ab.
     *
     * @return eine Liste aller Bestellungen als Iterable
     */
    public Iterable<OrderResponseDto> get_All() {
        Iterable<OrderResponseDto> Product_Orders = product_order_repository.findAllOrders();
        return Product_Orders;
    }

    /**
     * Erstellt eine neue Produktbestellung, verknüpft sie mit dem Kunden sowie dem Produkt 
     * und fügt die Bestellung der Historie des Kunden hinzu.
     *
     * @param new_order_request_dto das Datentransferobjekt mit Kundennummer und Produktnummer
     * @return die generierte Bestellnummer (ID) der neuen Bestellung, oder {@code null} falls Kunde oder Produkt nicht existieren
     */
    public Long create_Product_Order(OrderRequestDto new_order_request_dto) {
        Customer customer = customer_repository
                .findById(new_order_request_dto.client_number())
                .orElse(null);

        Product product = product_repository
                .findById(new_order_request_dto.ordered_product_number())
                .orElse(null);

        if (customer != null && product != null) {
            Product_Order new_product_order = new Product_Order(customer, product);
            Product_Order saved_product_order = product_order_repository.save(new_product_order);
            customer.addOrder(saved_product_order);
            customer_repository.save(customer);

            return saved_product_order.getOrder_number();
        } else {
            return null;
        }
    }

    /**
     * Löscht eine Bestellung anhand ihrer ID, sofern sie existiert.
     *
     * @param requestedId die ID der zu löschenden Bestellung
     * @return {@code true}, wenn die Bestellung gelöscht wurde; {@code false}, wenn sie nicht existierte
     */
    public boolean delete_By_Id(Long requestedId) {

        if (product_order_repository.existsById(requestedId)) {
            product_order_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }
}
