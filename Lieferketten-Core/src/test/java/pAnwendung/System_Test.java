/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Entitäten.Product;
import pAnwendung.REST_Customer_Test.CustomerRequestDto;
import pAnwendung.REST_Product_Order_Test.OrderRequestDto;
import tools.jackson.databind.ObjectMapper;


/**
 *
 * @author maxim
 */

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class System_Test {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    
     @Test
    void test_System() throws Exception {
        
        MvcResult result;
        String location;
        //erstell Produkt
        Product product = new Product(8.0, "Apfel");
        
        result=mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long product_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
       
        //erstell Stationen
        Pickup_Station pk1 = new Pickup_Station("Haltern am See");
        
        result=mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk1)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long pk1_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        Pickup_Station pk2 = new Pickup_Station("Dülmen");
        
        result=mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk2)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long pk2_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        Pickup_Station pk3 = new Pickup_Station("Marl");
        
        result=mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk3)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long pk3_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        Pickup_Station pk4 = new Pickup_Station("Dorsten");
        
        result=mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk4)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long pk4_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
       
        
        //erstell Kunden
        CustomerRequestDto c1 = new CustomerRequestDto("Michi",pk1_id);
        
        result=mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c1)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long c1_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
         
      
        CustomerRequestDto c2 = new CustomerRequestDto("Bob",pk2_id);
                       
        result=mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c2)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long c2_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        CustomerRequestDto c3 = new CustomerRequestDto("Hans",pk3_id);
        
        result=mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c3)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long c3_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
       
        CustomerRequestDto c4 = new CustomerRequestDto("Egon",pk4_id);
        
        result=mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c4)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location =result.getResponse().getHeader("Location");
        
        Long c4_id =Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        //erstell Aufträge 
        
        OrderRequestDto od1=new OrderRequestDto(c1_id,product_id);
        
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od1)))
                .andExpect(status().isCreated())
                .andReturn();
        
        OrderRequestDto od2=new OrderRequestDto(c2_id,product_id);
                
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od2)))
                .andExpect(status().isCreated())
                .andReturn();
        
        OrderRequestDto od3=new OrderRequestDto(c3_id,product_id);
        
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od3)))
                .andExpect(status().isCreated())
                .andReturn();
        
        OrderRequestDto od4=new OrderRequestDto(c4_id,product_id);
        
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od4)))
                .andExpect(status().isCreated())
                .andReturn();
        
        //berechne Route
        result=mockMvc.perform(get("/route")).andReturn();
                
        result=mockMvc.perform(get("/route/calculate")).andReturn();
        
       
    }
    
}
