package pAnwendung;

import pAnwendung.Controller.Controller_Product;
import pAnwendung.Entitäten.Product;
import pAnwendung.Repositorys.Product_Repository;

import java.util.List;
import java.util.Optional;
import static org.hamcrest.Matchers.hasSize;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import tools.jackson.databind.ObjectMapper;

/**
 * Integrationstest für den REST-Controller der Produkt-Ressource (Product).
 * Nutzt MockMvc, um Web-Anfragen an das Spring-Backend zu simulieren, und isoliert
 * den Datenzugriff über ein gemocktes Produkt-Repository.
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Product_Test {

    /** Simuliert HTTP-Aufrufe an die REST-Schnittstellen der Anwendung. */
    @Autowired
    private MockMvc mockMvc;

    /** Gemocktes Repository für den Zugriff auf die Produktdatenbank. */
    @MockitoBean
    private Product_Repository repo;

    /** Komponente zur JSON-Serialisierung und -Deserialisierung von Objekten. */
    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Testet das Abrufen eines spezifischen Produkts über seine eindeutige ID.
     * <p>
     * Verifiziert den HTTP-Status 200 (OK) für eine existierende Produktnummer 
     * sowie den Status 404 (Not Found) im Falle einer ungültigen ID.
     * </p>
     *
     * @throws Exception wenn bei der Ausführung der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Get_By_Id() throws Exception {

        // Setup Testdaten
        Product product = new Product(10.0, "Käse");
        product.setProduct_number(1L);

        // Mocking: Definition der Rückgabewerte für gefundene und nicht gefundene IDs
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        when(repo.findById(0L)).thenReturn(Optional.empty());

        // HTTP GET für existierendes Produkt simulieren und prüfen
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk());

        // HTTP GET für nicht existierendes Produkt simulieren und prüfen
        mockMvc.perform(get("/products/0"))
                .andExpect(status().isNotFound());
    }

    /**
     * Testet das Abrufen der vollständigen Liste aller Produkte.
     * <p>
     * Stellt sicher, dass das zurückgegebene JSON-Array die exakte Anzahl an Elementen
     * aufweist und alle Produktfelder wie ID, Name und Preis korrekt gemappt sind.
     * </p>
     *
     * @throws Exception wenn bei der Ausführung der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Get_All() throws Exception {

        // Setup Testdaten für zwei Produkte
        Product p1 = new Product(10.0, "Käse");
        p1.setProduct_number(1L);

        Product p2 = new Product(8.0, "Apfel");
        p2.setProduct_number(2L);

        // Mocking: Das Repository liefert die Produktliste zurück
        when(repo.findAll()).thenReturn(List.of(p1, p2));

        // HTTP GET ausführen und tiefgreifende JSON-Assertions vornehmen
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                // Erstes Produkt auswerten (Index 0)
                .andExpect(jsonPath("$[0].product_number").value(1))
                .andExpect(jsonPath("$[0].product_name").value("Käse"))
                .andExpect(jsonPath("$[0].price").value(10.0))
                // Zweites Produkt auswerten (Index 1)
                .andExpect(jsonPath("$[1].product_number").value(2))
                .andExpect(jsonPath("$[1].product_name").value("Apfel"))
                .andExpect(jsonPath("$[1].price").value(8.0));
    }

    /**
     * Testet das erfolgreiche Anlegen eines neuen Produkts im System.
     * <p>
     * Sendet ein Produktobjekt als serialisierten JSON-Body per POST-Request ab. Erwartet 
     * den HTTP-Status 201 (Created) sowie die korrekte Ziel-URL im Location-Header.
     * </p>
     *
     * @throws Exception wenn bei der Ausführung der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Create_Product() throws Exception {

        // Setup Testdaten
        Product product = new Product(8.0, "Apfel");
        product.setProduct_number(1L);

        // Mocking: Rückgabe beim Speichern des Produkts festlegen
        when(repo.save(any(Product.class))).thenReturn(product);

        // POST-Anfrage ausführen und Header-Inhalte validieren
        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/products/1"));
    }

    /**
     * Testet das erfolgreiche Löschen eines existierenden Produkts über dessen ID.
     * <p>
     * Verifiziert den HTTP-Status 204 (No Content) als Bestätigung und stellt sicher, 
     * dass die Löschoperation exakt einmal an die Datenbankschicht durchgereicht wurde.
     * </p>
     *
     * @throws Exception wenn bei der Ausführung der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Delete_Product() throws Exception {

        // Mocking: Produkt wird in der Datenbank gefunden
        when(repo.existsById(1L)).thenReturn(true);

        // HTTP DELETE ausführen und Status prüfen
        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNoContent());

        // Verifizieren, dass deleteById genau 1-mal mit der ID 1L aufgerufen wurde
        verify(repo, times(1)).deleteById(1L);
    }

    /**
     * Testet das Löschverhalten, wenn das zu löschende Produkt nicht existiert.
     * <p>
     * Erwartet, dass das Backend die Anfrage mit dem HTTP-Status 404 (Not Found) abweist.
     * </p>
     *
     * @throws Exception wenn bei der Ausführung der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Delete_Product_Not_Found() throws Exception {

        // Mocking: Produkt existiert nicht in der Datenbank
        when(repo.existsById(1L)).thenReturn(false);

        // HTTP DELETE ausführen und Fehlerstatus erwarten
        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNotFound());
    }
}
