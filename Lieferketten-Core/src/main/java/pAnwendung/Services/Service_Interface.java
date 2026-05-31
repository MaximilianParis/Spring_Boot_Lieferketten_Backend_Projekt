/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pAnwendung.Services;


import java.util.List;
import pAnwendung.Controller.Controller_Customer.CustomerRequestDto;
import pAnwendung.Controller.Controller_Customer.CustomerResponseDto;
import pAnwendung.Controller.Controller_Product_Order.OrderRequestDto;
import pAnwendung.Controller.Controller_Product_Order.OrderResponseDto;
import pAnwendung.Controller.Controller_Route.Route_Calc_Response_Dto;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Entitäten.Product;
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository.StationDistanceDto;

/**
 * Das ist ein Interface für die Service Schicht. Hier sind alle Methoden für die Controller angegeben.
 * Durch das Interface lässt sich die Service Schicht unabhängig vom Controller verändern.
 * @author maxim
 */
public interface Service_Interface {
    
    public Product find_By_Id_Product(Long requestedId);

    public Iterable<Product> get_All_Product();

    public Long create_Product_Product(Product new_product);

    public boolean delete_By_Id_Product(Long requestedId);
    
    public Customer find_By_Id_Customer(Long requestedId);

    public Iterable<CustomerResponseDto> get_All_Customer();

    public Long create_Customer_Customer(CustomerRequestDto new_customer_dto);
    
    public boolean delete_By_Id_Customer(Long requestedId);
    
    public Pickup_Station find_By_Id_Pickup_Station(Long requestedId);

    public Iterable<Pickup_Station> get_All_Pickup_Station();

    public Long create_Pickup_Station_Pickup_Station(Pickup_Station new_pickup_station);

    public boolean delete_By_Id_Pickup_Station(Long requestedId);
    
    public Product_Order find_By_Id_Product_Order(Long requestedId);

    public Iterable<OrderResponseDto> get_All_Product_Order();

    public Long create_Product_Order_Product_Order(OrderRequestDto new_order_request_dto);

    public boolean delete_By_Id_Product_Order(Long requestedId);
    
    public List<StationDistanceDto> get_Graph();
    
    public Route_Calc_Response_Dto calculate_Route();
    
    
}
