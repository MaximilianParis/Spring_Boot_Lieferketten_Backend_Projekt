/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung;

import java.util.List;
import java.util.Optional;
import static org.hamcrest.Matchers.hasSize;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Entitäten.Product;
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Product_Repository;
import pAnwendung.Repositorys.Product_Order_Repository;
import tools.jackson.databind.ObjectMapper;


/**
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Product_Order_Test {
    
    
   @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Product_Order_Repository repo;
    
    @MockitoBean
    private Customer_Repository repo1;
    
    @MockitoBean
    private Product_Repository repo2;

    @Autowired
    private ObjectMapper objectMapper;
    
     public record OrderRequestDto(Long client_number, Long ordered_product_number) {

    }


    @Test
    void test_Get_By_Id() throws Exception {

        Product product = new Product(10.0,"Milch");
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi",pickup_station);
        Product_Order product_order = new Product_Order(customer,product);
        product_order.setOrder_number(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(product_order));

        when(repo.findById(0L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/product_orders/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/product_orders/0"))
                .andExpect(status().isNotFound());
    }

    @Test
    void test_Get_All() throws Exception {

        Product product = new Product(10.0,"Milch");
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi",pickup_station);
        Product_Order po1 = new Product_Order(customer,product);
        po1.setOrder_number(1L);
        
      

        Product product1 = new Product(10.0,"Käse");
        Pickup_Station pickup_station1 = new Pickup_Station("Dülmen");
        Customer customer1 = new Customer("Bob",pickup_station1);
        Product_Order po2 = new Product_Order(customer1,product1);
        po2.setOrder_number(2L);

        when(repo.findAll()).thenReturn(List.of(po1, po2));

        mockMvc.perform(get("/product_orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Erste Station (Index 0)
                .andExpect(jsonPath("$[0].client.name").value("Michi"))
                .andExpect(jsonPath("$[0].ordered_product.product_name").value("Milch"))
                // Zweite Station (Index 1)
                .andExpect(jsonPath("$[1].client.name").value("Bob"))
                .andExpect(jsonPath("$[1].ordered_product.product_name").value("Käse"));
    }

    @Test
    void test_Create() throws Exception {

        Product product = new Product(10.0,"Milch");
        product.setProduct_number(1L);
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi",pickup_station);
        customer.setCustomer_number(1L);
        Product_Order po1 = new Product_Order(customer,product);
        po1.setOrder_number(1L);
        
        OrderRequestDto order_request_dto=new OrderRequestDto(1L,1L);
        
        when(repo.save(any(Product_Order.class))).thenReturn(po1);
        
        when(repo1.findById(1L)).thenReturn(Optional.of(customer));
        
        when(repo2.findById(1L)).thenReturn(Optional.of(product));
        
      

        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(order_request_dto)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/product_orders/1"));
    }

    @Test
    void test_Delete() throws Exception {

        when(repo.existsById(1L)).thenReturn(true);

        mockMvc.perform(delete("/product_orders/1"))
                .andExpect(status().isNoContent());

        verify(repo, times(1)).deleteById(1L);
    }

    @Test
    void test_Delete_Not_Found() throws Exception {

        when(repo.existsById(1L)).thenReturn(false);

        mockMvc.perform(delete("/product_orders/1"))
                .andExpect(status().isNotFound());
    }
}
