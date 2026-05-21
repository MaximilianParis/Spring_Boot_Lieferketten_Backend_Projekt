/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import org.springframework.stereotype.Service;
import pAnwendung.Entitäten.Product;
import pAnwendung.Repositorys.Product_Repository;

/**
 *
 * @author maxim
 */
@Service
public class Service_Product {

    private final Product_Repository produkt_repository;

    public Service_Product(Product_Repository produkt_repository) {
        this.produkt_repository = produkt_repository;
    }

    public Product find_By_Id(Long requestedId) {
        Product produkt = produkt_repository
                .findById(requestedId)
                .orElse(null);
        return produkt;
    }

    public Iterable<Product> get_All() {
        Iterable<Product> Products = produkt_repository.findAll();
        return Products;
    }

    public Long create_Product(Product new_product) {
        Product saved_product = produkt_repository.save(new_product);

        return saved_product.getProduct_number();

    }

    public boolean delete_By_Id(Long requestedId) {

        if (produkt_repository.existsById(requestedId)) {
            produkt_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }
}
