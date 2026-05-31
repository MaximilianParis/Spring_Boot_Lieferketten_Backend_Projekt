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
import pAnwendung.Controller.Controller_Product_Order.OrderRequestDto;
import pAnwendung.Controller.Controller_Product_Order.OrderResponseDto;
import pAnwendung.Entitäten.Customer;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Entitäten.Product;
import pAnwendung.Entitäten.Product_Order;
import pAnwendung.Repositorys.Customer_Repository;
import pAnwendung.Repositorys.Product_Repository;
import pAnwendung.Repositorys.Product_Order_Repository;
import tools.jackson.databind.ObjectMapper;

/**
 * Integrationstest für den REST-Controller der Produktbestellungen (Product Orders).
 * Prüft Endpunkte über MockMvc und isoliert die Datenbankschicht durch Mockito-Mocks 
 * für Bestellungen, Kunden und Produkte.
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Product_Order_Test {
    
    /** Komponente zur Simulation von HTTP-Aufrufen an das Web-Application-Context. */
   @Autowired
    private MockMvc mockMvc;

    /** Gemocktes Repository für die Produktbestellungen. */
    @MockitoBean
    private Product_Order_Repository repo;
    
    /** Gemocktes Repository für die Kunden. */
    @MockitoBean
    private Customer_Repository repo1;
    
    /** Gemocktes Repository für die Produkte. */
    @MockitoBean
    private Product_Repository repo2;

    /** Wandelt Java-Objekte in JSON um bzw. liest JSON ein. */
    @Autowired
    private ObjectMapper objectMapper;
            

    /**
     * Testet die HTTP GET-Anfrage für eine spezifische Bestellung anhand ihrer ID.
     * <p>
     * Bestätigt den HTTP-Status 200 (OK) für gültige IDs sowie den Status 404 (Not Found)
     * im Fall einer nicht vorhandenen Bestellung.
     * </p>
     *
     * @throws Exception bei Fehlern während der Request-Verarbeitung
     */
    @Test
    void test_Get_By_Id() throws Exception {

        // Setup Testdaten
        Product product = new Product(10.0, "Milch");
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi", pickup_station);
        Product_Order product_order = new Product_Order(customer, product);
        product_order.setOrder_number(1L);

        // Mocking definieren
        when(repo.findById(1L)).thenReturn(Optional.of(product_order));
        when(repo.findById(0L)).thenReturn(Optional.empty());

        // HTTP GET ausführen und Status verifizieren
        mockMvc.perform(get("/product_orders/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/product_orders/0"))
                .andExpect(status().isNotFound());
    }

    /**
     * Testet das Abrufen sämtlicher im System gespeicherten Produktbestellungen.
     * <p>
     * Validiert das Vorhandensein aller Objekte im resultierenden JSON-Array sowie die 
     * korrekte Verknüpfung der verschachtelten Attribute für Kunde und Produktbezeichnung.
     * </p>
     *
     * @throws Exception bei Fehlern während der Request-Verarbeitung
     */
    @Test
    void test_Get_All() throws Exception {

        // Setup Testdaten für die erste Bestellung
        Product product = new Product(10.0, "Milch");
        product.setProduct_number(1L);
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi", pickup_station);
        customer.setCustomer_number(1L);
        Product_Order po1 = new Product_Order(customer, product);
        po1.setOrder_number(1L);
        OrderResponseDto responsedto1=new OrderResponseDto(po1.getOrder_number(),customer.getCustomer_number(),po1.getOrder_number());
        
        
        // Setup Testdaten für die zweite Bestellung
        Product product1 = new Product(10.0, "Käse");
        product1.setProduct_number(2L);
        Pickup_Station pickup_station1 = new Pickup_Station("Dülmen");
        Customer customer1 = new Customer("Bob", pickup_station1);
        customer1.setCustomer_number(2L);
        Product_Order po2 = new Product_Order(customer1, product1);
        po2.setOrder_number(2L);
        OrderResponseDto responsedto2=new OrderResponseDto(po2.getOrder_number(),customer1.getCustomer_number(),po2.getOrder_number());
        
        

        // Mocking: Repositories liefern die vordefinierten Bestellungen
        when(repo.findAllOrders()).thenReturn(List.of(responsedto1, responsedto2));

        // GET-Anfrage senden und Werte tiefgreifend per jsonPath prüfen
        mockMvc.perform(get("/product_orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Erste Bestellung auswerten (Index 0)
                .andExpect(jsonPath("$[0].client_number").value(customer.getCustomer_number()))
                .andExpect(jsonPath("$[0].ordered_product_number").value(product.getProduct_number()))
                // Zweite Bestellung auswerten (Index 1)
                .andExpect(jsonPath("$[1].client_number").value(customer1.getCustomer_number()))
                .andExpect(jsonPath("$[1].ordered_product_number").value(product1.getProduct_number()));
    }

    /**
     * Testet den POST-Endpunkt zum Absenden einer neuen Produktbestellung.
     * <p>
     * Stellt sicher, dass das System bei Übergabe eines validen DTOs und vorhandener Relationen 
     * mit HTTP 201 (Created) antwortet und die URL der neuen Ressource im Location-Header bereitstellt.
     * </p>
     *
     * @throws Exception bei Fehlern während der Request-Verarbeitung
     */
    @Test
    void test_Create() throws Exception {

        // Setup verschachtelte Entitäten für den Kontext
        Product product = new Product(10.0, "Milch");
        product.setProduct_number(1L);
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi", pickup_station);
        customer.setCustomer_number(1L);
        Product_Order po1 = new Product_Order(customer, product);
        po1.setOrder_number(1L);
        
        // Erstellung der DTO-Anfrage
        OrderRequestDto order_request_dto = new OrderRequestDto(1L, 1L);
        
        // Mocking: Verknüpfte Entitäten müssen existieren und die ID der Bestellung muss zurückkommen
        when(repo.save(any(Product_Order.class))).thenReturn(po1);
        when(repo1.findById(1L)).thenReturn(Optional.of(customer));
        when(repo2.findById(1L)).thenReturn(Optional.of(product));

        // POST-Anfrage simulieren und Header validieren
        mockMvc.perform(post("/product_orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(order_request_dto)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/product_orders/1"));
    }

    /**
     * Testet das erfolgreiche Löschen einer existierenden Produktbestellung.
     * <p>
     * Verifiziert, dass ein HTTP-Status 204 (No Content) zurückgesendet wird und 
     * die Datenbankoperation `deleteById` exakt einmal getriggert wird.
     * </p>
     *
     * @throws Exception bei Fehlern während der Request-Verarbeitung
     */
    @Test
    void test_Delete() throws Exception {

        // Mocking: Die Bestellung existiert im Datenspeicher
        when(repo.existsById(1L)).thenReturn(true);

        // DELETE-Request simulieren
        mockMvc.perform(delete("/product_orders/1"))
                .andExpect(status().isNoContent());

        // Sicherstellen, dass das Repository den Löschauftrag verarbeitet hat
        verify(repo, times(1)).deleteById(1L);
    }

    /**
     * Testet den Löschversuch einer Bestellung, die nicht im System hinterlegt ist.
     * <p>
     * Erwartet als Rückmeldung des Endpunkts den HTTP-Status 404 (Not Found).
     * </p>
     *
     * @throws Exception bei Fehlern während der Request-Verarbeitung
     */
    @Test
    void test_Delete_Not_Found() throws Exception {

        // Mocking: Bestellung existiert nicht im Datenspeicher
        when(repo.existsById(1L)).thenReturn(false);

        // DELETE-Request ausführen und Fehlerzustand validieren
        mockMvc.perform(delete("/product_orders/1"))
                .andExpect(status().isNotFound());
    }
}
