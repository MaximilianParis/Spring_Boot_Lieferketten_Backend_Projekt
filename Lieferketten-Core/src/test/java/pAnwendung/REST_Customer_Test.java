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
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Pickup_Station_Repository;
import tools.jackson.databind.ObjectMapper;

/**
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Customer_Test {
    
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Customer_Repository repo;
    
    @MockitoBean
    private Pickup_Station_Repository repo1;

    @Autowired
    private ObjectMapper objectMapper;
    
    public record CustomerRequestDto(String name, Long Pickup_Station_number) {

    }


    @Test
    void test_Get_By_Id() throws Exception {

        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi",pickup_station);
        customer.setCustomer_number(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(customer));

        when(repo.findById(0L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/customers/0"))
                .andExpect(status().isNotFound());
    }

    @Test
    void test_Get_All() throws Exception {

        Pickup_Station pk1 = new Pickup_Station("Haltern am See");
        Customer c1 = new Customer("Michi",pk1);
        c1.setCustomer_number(1L);
        
      

        Pickup_Station pk2 = new Pickup_Station("Dülmen");
        Customer c2 = new Customer("Bob",pk2);
        c2.setCustomer_number(2L);

        when(repo.findAll()).thenReturn(List.of(c1, c2));

        mockMvc.perform(get("/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Erste Station (Index 0)
                .andExpect(jsonPath("$[0].customer_number").value(1))
                .andExpect(jsonPath("$[0].name").value("Michi"))
                .andExpect(jsonPath("$[0].order_pickup_station.name").value("Haltern am See"))
                // Zweite Station (Index 1)
                .andExpect(jsonPath("$[1].customer_number").value(2))
                .andExpect(jsonPath("$[1].name").value("Bob"))
                .andExpect(jsonPath("$[1].order_pickup_station.name").value("Dülmen"));
    }

    @Test
    void test_Create() throws Exception {

        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        pickup_station.setStation_number(1L);
        CustomerRequestDto customer_dto = new CustomerRequestDto("Michi",pickup_station.getStation_number());
        
        Customer customer = new Customer("Michi",pickup_station);
        customer.setCustomer_number(1L);
        
        when(repo.save(any(Customer.class))).thenReturn(customer);
        
        when(repo1.findById(pickup_station.getStation_number())).thenReturn(Optional.of(pickup_station));
        
      

        mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customer_dto)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/customers/1"));
    }

    @Test
    void test_Delete() throws Exception {

        when(repo.existsById(1L)).thenReturn(true);

        mockMvc.perform(delete("/customers/1"))
                .andExpect(status().isNoContent());

        verify(repo, times(1)).deleteById(1L);
    }

    @Test
    void test_Delete_Not_Found() throws Exception {

        when(repo.existsById(1L)).thenReturn(false);

        mockMvc.perform(delete("/customers/1"))
                .andExpect(status().isNotFound());
    }
}
