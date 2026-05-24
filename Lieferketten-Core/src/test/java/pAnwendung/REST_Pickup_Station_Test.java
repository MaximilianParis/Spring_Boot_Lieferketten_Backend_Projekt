/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung;

import java.util.ArrayList;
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
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository;
import pAnwendung.Repositorys.Pickup_Station_Repository;
import tools.jackson.databind.ObjectMapper;

/**
 * Integrationstest für den REST-Controller der Abholstationen-Ressource (Pickup Station).
 * Nutzt MockMvc zur Simulation von HTTP-Anfragen und Mockito-Mocks für den entkoppelten
 * Zugriff auf die Repositories.
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Pickup_Station_Test {
    
    /** Simuliert HTTP-Anfragen an die Controller-Endpunkte. */
    @Autowired
    private MockMvc mockMvc;

    /** Gemocktes Repository für den Zugriff auf Abholstationen. */
    @MockitoBean
    private Pickup_Station_Repository repo;
    
    /** Gemocktes Repository für den Zugriff auf Stationsdistanzen. */
    @MockitoBean
    private Pickup_Station_Distance_Repository repo1;
           
    /** Mapper zur Serialisierung von Entitäten in JSON-Strings. */
    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Testet das gezielte Abrufen einer Abholstation über ihre ID.
     * <p>
     * Verifiziert den HTTP-Status 200 (OK) für eine vorhandene Stationsnummer 
     * und HTTP-Status 404 (Not Found) für eine ungültige ID.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Get_By_Id() throws Exception {

        // Setup Testdaten
        Pickup_Station pickup_station = new Pickup_Station("Haltern am See");
        pickup_station.setStation_number(1L);

        // Mocking des Verhaltens bei ID-Suche
        when(repo.findById(1L)).thenReturn(Optional.of(pickup_station));
        when(repo.findById(0L)).thenReturn(Optional.empty());

        // HTTP-Abfrage für eine existierende Station prüfen
        mockMvc.perform(get("/pickup_stations/1"))
                .andExpect(status().isOk());

        // HTTP-Abfrage für eine nicht-existierende Station prüfen
        mockMvc.perform(get("/pickup_stations/0"))
                .andExpect(status().isNotFound());
    }

    /**
     * Testet das Abrufen der vollständigen Liste aller Abholstationen.
     * <p>
     * Stellt sicher, dass das zurückgegebene JSON-Array die korrekte Größe besitzt 
     * und die Feldwerte (ID, Name) exakt gemappt sind.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Get_All() throws Exception {

        // Setup Testdaten für zwei unterschiedliche Stationen
        Pickup_Station pk1 = new Pickup_Station("Haltern am See");
        pk1.setStation_number(1L);

        Pickup_Station pk2 = new Pickup_Station("Dülmen");
        pk2.setStation_number(2L);

        // Mocking: Rückgabe der Stationsliste definieren
        when(repo.findAll()).thenReturn(List.of(pk1, pk2));

        // HTTP-Abfrage ausführen und Struktur validieren
        mockMvc.perform(get("/pickup_stations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Erste Station (Index 0)
                .andExpect(jsonPath("$[0].station_number").value(1))
                .andExpect(jsonPath("$[0].name").value("Haltern am See"))
                // Zweite Station (Index 1)
                .andExpect(jsonPath("$[1].station_number").value(2))
                .andExpect(jsonPath("$[1].name").value("Dülmen"));
    }

    /**
     * Testet das Anlegen einer neuen Abholstation.
     * <p>
     * Simuliert einen POST-Request mit einem JSON-Body, triggert die interne Logik 
     * (inklusive des impliziten findAll-Aufrufs zur Distanzgenerierung) und überprüft 
     * den HTTP-Status 201 (Created) sowie den Location-Header.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Create() throws Exception {

        // Setup der Stationen, die sich im System befinden sollen
        Pickup_Station pickup_station1 = new Pickup_Station("Haltern am See");
        pickup_station1.setStation_number(1L);
        
        Pickup_Station pickup_station2 = new Pickup_Station("Dülmen");
        pickup_station2.setStation_number(2L);
        
        List<Pickup_Station> stations = new ArrayList<>();
        stations.add(pickup_station1);
        stations.add(pickup_station2);
        
        // Mocking: Speichern und Abrufen für die Distanzberechnung vorbereiten
        when(repo.save(any(Pickup_Station.class))).thenReturn(pickup_station1);
        when(repo.findAll()).thenReturn(stations);
               
        // POST-Request absenden und Antwort-Header validieren
        mockMvc.perform(post("/pickup_stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pickup_station1)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/pickup_stations/1"));
    }

    /**
     * Testet das erfolgreiche Löschen einer Abholstation über ihre ID.
     * <p>
     * Überprüft, ob das System mit HTTP 204 (No Content) antwortet und die Löschmethode 
     * auf dem Repository exakt einmal aufgerufen wird.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Delete() throws Exception {

        // Mocking: Station wird im System gefunden
        when(repo.existsById(1L)).thenReturn(true);

        // DELETE-Request ausführen
        mockMvc.perform(delete("/pickup_stations/1"))
                .andExpect(status().isNoContent());

        // Verifizieren, dass der Aufruf an das Repository durchgereicht wurde
        verify(repo, times(1)).deleteById(1L);
    }

    /**
     * Testet den Löschversuch einer nicht existierenden Abholstation.
     * <p>
     * Erwartet, dass der Endpunkt mit dem HTTP-Status 404 (Not Found) abbricht.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Delete_Not_Found() throws Exception {

        // Mocking: Station existiert nicht in der Datenbank
        when(repo.existsById(1L)).thenReturn(false);

        // DELETE-Request ausführen und Fehlerstatus erwarten
        mockMvc.perform(delete("/pickup_stations/1"))
                .andExpect(status().isNotFound());
    }
}
