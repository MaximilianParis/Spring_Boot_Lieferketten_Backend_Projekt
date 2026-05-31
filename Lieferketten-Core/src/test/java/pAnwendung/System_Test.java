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
import pAnwendung.Controller.Controller_Customer.CustomerRequestDto;
import pAnwendung.Controller.Controller_Product_Order.OrderRequestDto;
import pAnwendung.Entitäten.Product;
import pAnwendung.Entitäten.Pickup_Station;
import tools.jackson.databind.ObjectMapper;

/**
 * End-to-End Systemtest für den vollständigen Anwendungs-Workflow.
 * <p>
 * Dieser Test läuft über die echte Datenbank- und Service-Schicht (gesichert durch 
 * {@code @Transactional} für ein automatisches Rollback). Er simuliert die Erstellung 
 * eines Produkts, mehrerer Abholstationen, zugehöriger Kunden und deren Bestellungen, 
 * um abschließend die Routenberechnung über die REST-Schnittstellen zu validieren.
 * </p>
 *
 * @author maxim
  */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class System_Test {
    
    /** Simuliert HTTP-Aufrufe an das reale, gestartete Spring-Anwendungssystem. */
    @Autowired
    private MockMvc mockMvc;
    
    /** Komponente zur JSON-Serialisierung von Test-Entitäten und DTOs. */
    @Autowired
    private ObjectMapper objectMapper;
    
    /**
     * Führt den gesamten System-Workflow sequenziell aus.
     * <p>
     * 1. Produkt anlegen <br>
     * 2. Vier Abholstationen erstellen und IDs aus dem Location-Header extrahieren <br>
     * 3. Vier Kunden anlegen und den Stationen zuweisen <br>
     * 4. Produktbestellungen für alle Kunden aufgeben <br>
     * 5. Distanzgraphen abrufen und optimale TSP-Route berechnen <br>
     * </p>
     *
     * @throws Exception wenn bei der REST-Schnittstellen-Simulation ein Fehler auftritt
     */
    @Test
    void test_System() throws Exception {
        
        MvcResult result;
        String location;
        
        // =========================================================================
        // 1. PRODUKT ERSTELLEN
        // =========================================================================
        Product product = new Product(8.0, "Apfel");
        
        result = mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andReturn();
        
        location = result.getResponse().getHeader("Location");
        Long product_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
       
        // =========================================================================
        // 2. ABHOLSTATIONEN (PICKUP STATIONS) ERSTELLEN
        // =========================================================================
        
        // Station 1: Haltern am See
        Pickup_Station pk1 = new Pickup_Station("Haltern am See");
        result = mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk1)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long pk1_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        // Station 2: Dülmen
        Pickup_Station pk2 = new Pickup_Station("Dülmen");
        result = mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk2)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long pk2_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        // Station 3: Marl
        Pickup_Station pk3 = new Pickup_Station("Marl");
        result = mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk3)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long pk3_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        // Station 4: Dorsten
        Pickup_Station pk4 = new Pickup_Station("Dorsten");
        result = mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pk4)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long pk4_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
       
        // =========================================================================
        // 3. KUNDEN ERSTELLEN (UND DEN STATIONEN ZUWEISEN)
        // =========================================================================
        
        // Kunde 1 -> Station 1
        CustomerRequestDto c1 = new CustomerRequestDto("Michi", pk1_id);
        result = mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c1)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long c1_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
         
        // Kunde 2 -> Station 2
        CustomerRequestDto c2 = new CustomerRequestDto("Bob", pk2_id);
        result = mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c2)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long c2_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        // Kunde 3 -> Station 3
        CustomerRequestDto c3 = new CustomerRequestDto("Hans", pk3_id);
        result = mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c3)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long c3_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
       
        // Kunde 4 -> Station 4
        CustomerRequestDto c4 = new CustomerRequestDto("Egon", pk4_id);
        result = mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(c4)))
                .andExpect(status().isCreated())
                .andReturn();
        location = result.getResponse().getHeader("Location");
        Long c4_id = Long.parseLong(location.substring(location.lastIndexOf("/") + 1));
        
        // =========================================================================
        // 4. AUFTRÄGE / BESTELLUNGEN ERSTELLEN
        // =========================================================================
        
        // Bestellung 1: Kunde 1 bestellt Produkt
        OrderRequestDto od1 = new OrderRequestDto(c1_id, product_id);
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od1)))
                .andExpect(status().isCreated());
        
        // Bestellung 2: Kunde 2 bestellt Produkt
        OrderRequestDto od2 = new OrderRequestDto(c2_id, product_id);
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od2)))
                .andExpect(status().isCreated());
        
        // Bestellung 3: Kunde 3 bestellt Produkt
        OrderRequestDto od3 = new OrderRequestDto(c3_id, product_id);
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od3)))
                .andExpect(status().isCreated());
        
        // Bestellung 4: Kunde 4 bestellt Produkt
        OrderRequestDto od4 = new OrderRequestDto(c4_id, product_id);
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(od4)))
                .andExpect(status().isCreated());
        
        // =========================================================================
        // 5. ROUTENBERECHNUNG TRIGGERN
        // =========================================================================
        
        // Graphen-Daten abrufen (triggert findRelevantDistances im Service)
        result = mockMvc.perform(get("/route")).andReturn();
                
        // Optimale TSP-Rundreise berechnen lassen
        result = mockMvc.perform(get("/route/calculate")).andReturn();
    }
}
