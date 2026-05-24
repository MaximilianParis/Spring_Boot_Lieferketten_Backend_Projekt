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
 * Integrationstest für den REST-Controller der Kunden-Ressource.
 * Nutzt MockMvc, um HTTP-Anfragen zu simulieren, während die Repositories 
 * über Mockito gemockt werden.
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Customer_Test {
    
    /** Simuliert HTTP-Anfragen an die Controller-Endpunkte. */
    @Autowired
    private MockMvc mockMvc;

    /** Gemocktes Repository für den Kundenzugriff. */
    @MockitoBean
    private Customer_Repository repo;
    
    /** Gemocktes Repository für den Zugriff auf Abholstationen. */
    @MockitoBean
    private Pickup_Station_Repository repo1;

    /** Mapper zur Serialisierung von Objekten in JSON-Strings. */
    @Autowired
    private ObjectMapper objectMapper;
    
    /**
     * Lokales Datentransferobjekt (DTO) zur Repräsentation von Kundenanfragen im Test.
     *
     * @param name                  der Name des Kunden
     * @param Pickup_Station_number die ID der zugeordneten Abholstation
     */
    public record CustomerRequestDto(String name, Long Pickup_Station_number) {

    }

    /**
     * Testet das Abrufen eines Kunden über seine ID.
     * <p>
     * Überprüft, ob bei einer existierenden ID ein HTTP 200 (OK) und bei einer 
     * nicht existierenden ID ein HTTP 404 (Not Found) zurückgegeben wird.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Get_By_Id() throws Exception {

        // Setup Testdaten
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        Customer customer = new Customer("Michi", pickup_station);
        customer.setCustomer_number(1L);

        // Mocking des Repository-Verhaltens
        when(repo.findById(1L)).thenReturn(Optional.of(customer));
        when(repo.findById(0L)).thenReturn(Optional.empty());

        // HTTP-Abfrage für existierenden Kunden ausführen & prüfen
        mockMvc.perform(get("/customers/1"))
                .andExpect(status().isOk());

        // HTTP-Abfrage für nicht-existierenden Kunden ausführen & prüfen
        mockMvc.perform(get("/customers/0"))
                .andExpect(status().isNotFound());
    }

    /**
     * Testet das Abrufen aller registrierten Kunden.
     * <p>
     * Überprüft, ob die Liste korrekt als JSON-Array mit den erwarteten 
     * Attributen und Werten zurückgegeben wird.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Get_All() throws Exception {

        // Setup Testdaten für Kunden 1
        Pickup_Station pk1 = new Pickup_Station("Haltern am See");
        Customer c1 = new Customer("Michi", pk1);
        c1.setCustomer_number(1L);
        
        // Setup Testdaten für Kunden 2
        Pickup_Station pk2 = new Pickup_Station("Dülmen");
        Customer c2 = new Customer("Bob", pk2);
        c2.setCustomer_number(2L);

        // Mocking: Rückgabe der Liste definieren
        when(repo.findAll()).thenReturn(List.of(c1, c2));

        // HTTP-Abfrage ausführen und die JSON-Struktur validieren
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

    /**
     * Testet die erfolgreiche Erstellung eines neuen Kunden.
     * <p>
     * Sendet ein DTO als JSON per POST ab und überprüft, ob der HTTP-Status 210 (Created) 
     * geliefert wird und der Location-Header auf die neue Ressourcen-URL verweist.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Create() throws Exception {

        // Setup Testdaten (Eingabe-DTO und Mock-Rückgabewerte)
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        pickup_station.setStation_number(1L);
        CustomerRequestDto customer_dto = new CustomerRequestDto("Michi", pickup_station.getStation_number());
        
        Customer customer = new Customer("Michi", pickup_station);
        customer.setCustomer_number(1L);
        
        // Mocking: Station muss gefunden werden, Kunde wird beim Speichern zurückgegeben
        when(repo.save(any(Customer.class))).thenReturn(customer);
        when(repo1.findById(pickup_station.getStation_number())).thenReturn(Optional.of(pickup_station));

        // POST-Anfrage mit JSON-Body senden und Location-Header prüfen
        mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customer_dto)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/customers/1"));
    }

    /**
     * Testet das erfolgreiche Löschen eines existierenden Kunden.
     * <p>
     * Überprüft, ob der HTTP-Status 204 (No Content) zurückgegeben und die 
     * Methode {@code deleteById} auf dem Repository genau einmal aufgerufen wird.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Delete() throws Exception {

        // Mocking: Kunde existiert in der Datenbank
        when(repo.existsById(1L)).thenReturn(true);

        // DELETE-Anfrage ausführen und Status prüfen
        mockMvc.perform(delete("/customers/1"))
                .andExpect(status().isNoContent());

        // Verifizieren, dass der Löschbefehl an das Repository weitergegeben wurde
        verify(repo, times(1)).deleteById(1L);
    }

    /**
     * Testet das Verhalten beim Löschversuch eines nicht existierenden Kunden.
     * <p>
     * Überprüft, ob das System mit dem HTTP-Status 404 (Not Found) antwortet.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Delete_Not_Found() throws Exception {

        // Mocking: Kunde existiert nicht in der Datenbank
        when(repo.existsById(1L)).thenReturn(false);

        // DELETE-Anfrage ausführen und erwarten, dass die Ressource nicht gefunden wird
        mockMvc.perform(delete("/customers/1"))
                .andExpect(status().isNotFound());
    }
}
