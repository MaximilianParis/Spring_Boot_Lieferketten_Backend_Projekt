/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import org.springframework.stereotype.Service;
import pAnwendung.Entitäten.Product;
import pAnwendung.Repositorys.Product_Repository;

/**
 * Dieser Service verwaltet die Geschäftslogik für die Produkte.
 * Er stellt die standardmäßigen CRUD-Operationen für Produktentitäten bereit.
 *
 * @author maxim
 */
@Service
public class Service_Product {

    /** Repository für den Datenbankzugriff auf die Produktdaten. */
    private final Product_Repository produkt_repository;

    /**
     * Konstruktor für die DI (Dependency Injection) des Produkt-Repositories.
     *
     * @param produkt_repository das Repository für Produkte
     */
    public Service_Product(Product_Repository produkt_repository) {
        this.produkt_repository = produkt_repository;
    }

    /**
     * Sucht ein Produkt anhand seiner eindeutigen ID.
     *
     * @param requestedId die ID des gesuchten Produkts
     * @return das gefundene Produkt, oder {@code null} falls kein Eintrag existiert
     */
    public Product find_By_Id(Long requestedId) {
        Product produkt = produkt_repository
                .findById(requestedId)
                .orElse(null);
        return produkt;
    }

    /**
     * Ruft alle im System registrierten Produkte ab.
     *
     * @return eine Liste aller Produkte als Iterable
     */
    public Iterable<Product> get_All() {
        Iterable<Product> Products = produkt_repository.findAll();
        return Products;
    }

    /**
     * Erstellt ein neues Produkt im System und speichert es in der Datenbank.
     *
     * @param new_product die Daten des neu anzulegenden Produkts
     * @return die generierte Produktnummer (ID) des neuen Produkts
     */
    public Long create_Product(Product new_product) {
        Product saved_product = produkt_repository.save(new_product);

        return saved_product.getProduct_number();
    }

    /**
     * Löscht ein Produkt anhand seiner ID, sofern es existiert.
     *
     * @param requestedId die ID des zu löschenden Produkts
     * @return {@code true}, wenn das Produkt gelöscht wurde; {@code false}, wenn es nicht existierte
     */
    public boolean delete_By_Id(Long requestedId) {

        if (produkt_repository.existsById(requestedId)) {
            produkt_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }
}
