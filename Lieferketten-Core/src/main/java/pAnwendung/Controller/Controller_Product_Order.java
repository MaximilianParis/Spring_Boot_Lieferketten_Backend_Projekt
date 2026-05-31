/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Controller;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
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
 *
 * Hier ist ein Controller implementiert für die Operationen Get,Post,Delete für
 * Bestellungen von Kunden. Dieser Hängt von der Service Schicht
 * service_interface ab. Dabei wird die meiste Logik auf die Service Schicht
 * abgeschoben. So ist der Controller unabhängig vom Service.
 */
@RestController
@RequestMapping("/product_orders")
@CrossOrigin(origins = "http://localhost:5173")
public class Controller_Product_Order {

    public record OrderRequestDto(Long client_number, Long ordered_product_number) {

    }
    
    public record OrderResponseDto(Long order_number,Long client_number, Long ordered_product_number) {

    }
        
    /**
     * Interface für die Geschäftslogik
     */
    private final Service_Interface service_interface;

    /**
     * Konstruktor für die DI (Dependency Injection) des Service_Interface.
     *
     * @param service_interface Objekt einer implementierende Klasse des
     * Service_Interface.
     */
    public Controller_Product_Order(Service_Interface service_interface) {
        this.service_interface = service_interface;

    }

    /**
     * Die Methode sucht nach einer Bestellung, dieses ist über die PathVariable
     * requestedId im Pfad spezifiziert und gibt dieses zurück.
     *
     * @param requestedId id von einer Bestellung.
     * @return Falls die requestedId exitsiert wird die Bestellung zurückgegeben
     * mit Status ok sonst wird notFound zurückgegeben.
     */
    @GetMapping("/{requestedId}")
    public ResponseEntity<Product_Order> find_By_Id(@PathVariable Long requestedId) {
        Product_Order product_order = service_interface.find_By_Id_Product_Order(requestedId);
        if (product_order != null) {
            return ResponseEntity.ok(product_order);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Hier werden alle Bestellungen zurückgegeben.
     *
     * @return Alle Bestellungen mit ok, falls keine Bestellung existiert gibt
     * es noContent zurück.
     */
    @GetMapping("")
    public ResponseEntity<Iterable<OrderResponseDto>> get_All() {
        Iterable<OrderResponseDto> Product_Orders = service_interface.get_All_Product_Order();
        if (Product_Orders.iterator().hasNext()) {
            return ResponseEntity.ok(Product_Orders);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    /**
     * Diese Methode lässt sich eine Bestellung von der Service Schicht
     * erstellen und schickt diese an den Client. Dabei wird nur die Nummer der
     * Bestellung von der Service Schicht an den Controller übergeben, so weiß
     * der Controller so wenig wie möglich über die Service Schicht.
     *
     * @param new_order_request_dto Neues Objekt welches den Kunden und das
     * bestellte Produkt angibt.
     * @param ucb Das ist ein Uri-Builder. Damit der Client später die
     * Bestellung abfragen, kann wird der Pfad in die Antwort der Methode
     * eingefügt.
     * @return Status created mit dem Ort der neuen Bestellung.
     */
    @PostMapping
    public ResponseEntity<Void> create_Product_Order(@RequestBody OrderRequestDto new_order_request_dto, UriComponentsBuilder ucb) {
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

    /**
     * Mit dieser Funktion lassen sich Bestellungen loeschen.
     *
     * @param requestedId id von einer Bestellung.
     * @return gibt noContent zurück falls es eine Bestellung mit der Nummer
     * gibt, sonst wird der Client darüber informiert, dass es keine Bestellung
     * mit der Nummer gibt.
     */
    @DeleteMapping("/{requestedId}")
    public ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Product_Order(requestedId)) {

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
