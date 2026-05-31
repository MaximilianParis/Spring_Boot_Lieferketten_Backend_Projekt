
package pAnwendung.Controller;

import java.net.URI;
import java.util.List;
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
import pAnwendung.Entitäten.Customer;
import pAnwendung.Services.Service_Interface;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author maxim
 *
 * Hier ist ein Controller implementiert für die Operationen Get,Post,Delete für
 * Kunden. Dieser Hängt von der Service Schicht service_interface ab. Dabei wird
 * die meiste Logik auf die Service Schicht abgeschoben. So ist der Controller
 * unabhängig vom Service.
 */
@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "http://localhost:5173")
public class Controller_Customer {

    public record CustomerRequestDto(String name, Long pickup_station_number) {

    }
    
     public record CustomerResponseDto(Long customer_number,String name, Long pickup_station_number,List<Long> Orders) {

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
    public Controller_Customer(Service_Interface service_interface) {
        this.service_interface = service_interface;

    }

    /**
     * Die Methode sucht nach einem Kunden, diese ist über die PathVariable
     * requestedId im Pfad spezifiziert und gibt diesen zurück.
     *
     * @param requestedId id von einem Kunden.
     * @return Falls die requestedId exitsiert wird der Kunden zurückgegeben mit
     * Status ok sonst wird notFound zurückgegeben.
     */
    @GetMapping("/{requestedId}")
    public ResponseEntity<Customer> find_By_Id(@PathVariable Long requestedId) {
        Customer customer = service_interface.find_By_Id_Customer(requestedId);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Hier werden alle Kunden zurückgegeben.
     *
     * @return Alle Bestellungen mit ok, falls keine Kunde existiert gibt es
     * noContent zurück.
     */
    @GetMapping("")
    public ResponseEntity<Iterable<CustomerResponseDto>> get_All() {
        Iterable<CustomerResponseDto> Customers = service_interface.get_All_Customer();
        if (Customers.iterator().hasNext()) {
            return ResponseEntity.ok(Customers);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    /**
     * Diese Methode lässt sich einen Kunden von der Service Schicht erstellen
     * und schickt diesen an den Client. Dabei wird nur die Nummer des Kunden
     * von der Service Schicht an den Controller übergeben, so weiß der
     * Controller so wenig wie möglich über die Service Schicht.
     *
     * @param new_order_request_dto objekt welches den Namen des Kunden und die
     * zugehörige Station zum Abholen von Bestellungen angibt.
     * @param ucb Das ist ein Uri-Builder. Damit der Client später den Kunden
     * abfragen kann, wird der Pfad in die Antwort der Methode eingefügt.
     * @return Status created mit dem Ort des neuen Kunden.
     */
    @PostMapping
    public ResponseEntity<Void> create_Customer(@RequestBody CustomerRequestDto new_customer_dto, UriComponentsBuilder ucb) {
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

    /**
     * Mit dieser Funktion lassen sich Kunden löschen.
     *
     * @param requestedId id von einem Kunden.
     * @return gibt noContent zurück falls es einen Kunden mit der Nummer gibt,
     * sonst wird der Client darüber informiert, dass es keine Kunden mit der
     * Nummer gibt.
     */
    @DeleteMapping("/{requestedId}")
    public ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Customer(requestedId)) {

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
