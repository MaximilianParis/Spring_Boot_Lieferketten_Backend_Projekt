/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;


import org.springframework.stereotype.Service;
import pAnwendung.Controller.Controller_Product_Order.OrderRequestDto;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Product;
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Product_Order_Repository;
import pAnwendung.Repositorys.Product_Repository;

/**
 *
 * @author maxim
 */
@Service
public class Service_Product_Order {

    

    private final Product_Repository product_repository;

    private final Customer_Repository customer_repository;

    private final Product_Order_Repository product_order_repository;

    public Service_Product_Order(Customer_Repository customer_repository, Product_Order_Repository product_order_repository, Product_Repository product_repository) {
        this.customer_repository = customer_repository;
        this.product_order_repository = product_order_repository;
        this.product_repository = product_repository;

    }

    public Product_Order find_By_Id(Long requestedId) {
        Product_Order product_order = product_order_repository
                .findById(requestedId)
                .orElse(null);
        return product_order;
    }

    public Iterable<Product_Order> get_All() {
        Iterable<Product_Order> Product_Orders = product_order_repository.findAll();
        return Product_Orders;
    }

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

    public boolean delete_By_Id(Long requestedId) {

        if (product_order_repository.existsById(requestedId)) {
            product_order_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }

}
