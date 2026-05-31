/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pAnwendung.Repositorys;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import pAnwendung.Controller.Controller_Product_Order.OrderRequestDto;
import pAnwendung.Controller.Controller_Product_Order.OrderResponseDto;
import pAnwendung.Entitäten.Product_Order;

/**
 * CRUD Repo für Bestellungen.
 *
 * @author maxim
 */
public interface Product_Order_Repository extends CrudRepository<Product_Order, Long> {

    @Query("""
    SELECT
        po.order_number,
        po.client.customer_number,
        po.ordered_product.product_number
       
    FROM Product_Order po
    
""")
    List<OrderResponseDto> findAllOrders();
}
