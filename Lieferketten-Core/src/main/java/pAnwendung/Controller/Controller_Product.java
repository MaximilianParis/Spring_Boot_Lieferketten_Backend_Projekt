package pAnwendung.Controller;

import pAnwendung.Entitäten.Product;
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
 * Produkte. Dieser Hängt von der Service Schicht service_interface ab. Dabei
 * wird die meiste Logik auf die Service Schicht abgeschoben. So ist der
 * Controller unabhängig vom Service.
 */
@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:5173")
public class Controller_Product {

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
    public Controller_Product(Service_Interface service_interface) {
        this.service_interface = service_interface;
    }

    /**
     * Die Methode sucht nach einem Produkt, dieses ist über die PathVariable
     * requestedId im Pfad spezifiziert und gibt dieses zurück.
     *
     * @param requestedId id von einem Produkt.
     * @return Falls die requestedId exitsiert wird das Produkt zurückgegeben
     * mit Status ok sonst wird notFound zurückgegeben.
     */
    @GetMapping("/{requestedId}")
    public ResponseEntity<Product> find_By_Id(@PathVariable Long requestedId) {
        Product produkt = service_interface.find_By_Id_Product(requestedId);
        if (produkt != null) {
            return ResponseEntity.ok(produkt);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Hier werden alle Produkte zurückgegeben.
     *
     * @return Alle Prdoukte mit ok, falls kein Produkt existiert gibt es
     * noContent zurück.
     */
    @GetMapping("")
    public ResponseEntity<Iterable<Product>> get_All() {
        Iterable<Product> Products = service_interface.get_All_Product();
        if (Products.iterator().hasNext()) {
            return ResponseEntity.ok(Products);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    /**
     * Diese Methode lässt sich ein Produkt von der Service Schicht erstellen
     * und schickt dieses an den Client. Dabei wird nur die Nummer desProduktes
     * von der Service Schicht an den Controller übergeben, so weiß der
     * Controller so wenig wie möglich über die Service Schicht.
     *
     * @param new_product Neues Produkt Objekt in welchem die Parameter Preis
     * und Name anzugeben sind.
     * @param ucb Das ist ein Uri Builder, damit der CLient später das Produkt
     * Abfragen kann wird der Pfad in die Antwort der Methode eingefügt.
     * @return Status created mit dem Ort des neuen Produktes.
     */
    @PostMapping
    public ResponseEntity<Void> create_Product(@RequestBody Product new_product, UriComponentsBuilder ucb) {
        Long id = service_interface.create_Product_Product(new_product);
        URI location_of_new_product = ucb
                .path("products/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location_of_new_product).build();
    }

    /**
     * Mit dieser Funktion lassen sich Produkte loeschen.
     *
     * @param requestedId id von einem Produkt.
     * @return gibt noContent zurück falls es ein produkt mit der Nummer gibt,
     * sonst wird der Client darüber informiert, dass es kein Produkt mit der
     * Nummer gibt.
     */
    @DeleteMapping("/{requestedId}")
    public ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Product(requestedId)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
