/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import java.util.List;
import org.springframework.stereotype.Service;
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
 *
 * @author maxim
 * 
 * Diese Klasse implementiert das Service_Interface. Diese ist in 5 Unterklassen aufgeteilt.
 * Dabei gibt es pro Controller eine auf diesen zugeschnittenen Service, welcher von dieser Klasse
 * aufgerufen wird. Damit kann für jeden Controller eine individuelle Lösung implementiert werden
 * und die Logik wird verteilt.
 */
@Service
public class Service_Interface_Implementation implements Service_Interface {

    private final Service_Customer service_customer;
    private final Service_Pickup_Station pickup_station_service;
    private final Service_Product service_product;
    private final Service_Product_Order service_product_order;
    private final Service_Route_Calculator service_route_calculator;

    public Service_Interface_Implementation(Service_Customer service_customer, Service_Pickup_Station pickup_station_service, Service_Product service_product, Service_Product_Order service_product_order, Service_Route_Calculator service_route_calculator) {
        this.service_customer = service_customer;
        this.pickup_station_service = pickup_station_service;
        this.service_product = service_product;
        this.service_product_order = service_product_order;
        this.service_route_calculator = service_route_calculator;
    }

    @Override
    public Product find_By_Id_Product(Long requestedId) {
        return service_product.find_By_Id(requestedId);
    }

    @Override
    public Iterable<Product> get_All_Product() {
        return service_product.get_All();
    }

    @Override
    public Long create_Product_Product(Product new_product) {
        return service_product.create_Product(new_product);
    }

    @Override
    public boolean delete_By_Id_Product(Long requestedId) {
        return service_product.delete_By_Id(requestedId);
    }

    @Override
    public Customer find_By_Id_Customer(Long requestedId) {
        return service_customer.find_By_Id(requestedId);
    }

    @Override
    public Iterable<CustomerResponseDto> get_All_Customer() {
        return service_customer.get_All();
    }

    @Override
    public Long create_Customer_Customer(CustomerRequestDto new_customer_dto) {
        return service_customer.create_Customer(new_customer_dto);
    }

    @Override
    public boolean delete_By_Id_Customer(Long requestedId) {
        return service_customer.delete_By_Id(requestedId);
    }

    @Override
    public Pickup_Station find_By_Id_Pickup_Station(Long requestedId) {
        return pickup_station_service.find_By_Id(requestedId);
    }

    @Override
    public Iterable<Pickup_Station> get_All_Pickup_Station() {
        return pickup_station_service.get_All();
    }

    @Override
    public Long create_Pickup_Station_Pickup_Station(Pickup_Station new_pickup_station) {
        return pickup_station_service.create_Pickup_Station(new_pickup_station);
    }

    @Override
    public boolean delete_By_Id_Pickup_Station(Long requestedId) {
        return pickup_station_service.delete_By_Id(requestedId);
    }

    @Override
    public Product_Order find_By_Id_Product_Order(Long requestedId) {
        return service_product_order.find_By_Id(requestedId);
    }

    @Override
    public Iterable<OrderResponseDto> get_All_Product_Order() {
        return service_product_order.get_All();
    }

    @Override
    public Long create_Product_Order_Product_Order(OrderRequestDto new_order_request_dto) {
        return service_product_order.create_Product_Order(new_order_request_dto);
    }

    @Override
    public boolean delete_By_Id_Product_Order(Long requestedId) {
        return service_product_order.delete_By_Id(requestedId);
    }

    @Override
    public List<StationDistanceDto> get_Graph() {
        return service_route_calculator.get_Graph();
    }

    @Override
    public Route_Calc_Response_Dto calculate_Route() {
        return service_route_calculator.calculate_Route();
    }

}
