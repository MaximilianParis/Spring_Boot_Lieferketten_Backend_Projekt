/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository.StationDistanceDto;

/**
 * Integrationstest für den Routen- und Graphen-Controller (Route Calculator).
 * Validiert die Endpunkte für den Abruf des Distanzgraphen sowie die mathematisch 
 * korrekte Routenberechnung des Traveling-Salesman-Problems (TSP).
 *
 * @author maxim
  */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Route_Test {
    
    /** Komponente zur Simulation von HTTP GET-Aufrufen an die Web-Schnittstellen. */
    @Autowired
    private MockMvc mockMvc;
                
    /** Gemocktes Repository für den Zugriff auf die Distanzdaten der Stationen. */
    @MockitoBean
    private Pickup_Station_Distance_Repository repo;
    
    /**
     * Testet den Endpunkt zum Abrufen des Distanzgraphen.
     * <p>
     * Überprüft das Verhalten bei einer leeren Datenbank (HTTP 204 No Content) sowie 
     * die korrekte Struktur der DTOs im JSON-Array (HTTP 200 OK) bei befülltem System.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_get_Graph() throws Exception {
        
        // 1. Fall: Keine Distanzdaten vorhanden -> HTTP 204 erwartet
        when(repo.findRelevantDistances()).thenReturn(new ArrayList<StationDistanceDto>());
        
        mockMvc.perform(get("/route"))
                .andExpect(status().isNoContent());

        // 2. Fall: Distanzdaten vorhanden -> Struktur des Graphen prüfen
        List<StationDistanceDto> distances = new ArrayList<>();
       
        // Zugrundeliegende Testmatrix für die Stationen 0, 1, 2, 3
        int[][] matrix1 = {
            { 0, 10, 15, 20},
            {10,  0, 35, 15},
            {15, 35,  0, 12},
            {20, 15, 12,  0}
        };
        
        // Befüllen der flachen DTO-Liste analog zur symmetrischen Matrix
        distances.add(new StationDistanceDto(0L, 1L, 10));
        distances.add(new StationDistanceDto(0L, 2L, 15));
        distances.add(new StationDistanceDto(0L, 3L, 20));
        distances.add(new StationDistanceDto(1L, 2L, 35));
        distances.add(new StationDistanceDto(1L, 3L, 15));
        distances.add(new StationDistanceDto(2L, 3L, 12));
       
        when(repo.findRelevantDistances()).thenReturn(distances);
     
        // HTTP GET ausführen und prüfen, ob stationA je Eintrag korrekt sequenziert ist
        mockMvc.perform(get("/route"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].stationA").value(0))
                .andExpect(jsonPath("$[1].stationA").value(0))
                .andExpect(jsonPath("$[2].stationA").value(0))
                .andExpect(jsonPath("$[3].stationA").value(1))
                .andExpect(jsonPath("$[4].stationA").value(1))
                .andExpect(jsonPath("$[5].stationA").value(2));
    }
    
    /**
     * Testet die Berechnung der optimalen Route (TSP-Solver).
     * <p>
     * Verifiziert anhand von zwei unterschiedlichen Stationskonstellationen, ob das 
     * mathematische Backtracking korrekt funktioniert. Index 0 des Ergebnis-Arrays 
     * muss die minimale Gesamtdistanz (52) halten, während die restlichen Indizes den Pfad beschreiben.
     * </p>
     *
     * @throws Exception wenn bei der HTTP-Simulation ein Fehler auftritt
     */
    @Test
    void test_Calc_Route() throws Exception {
        
        // 1. Fall: Keine Distanzdaten vorhanden -> HTTP 204 erwartet
        when(repo.findRelevantDistances()).thenReturn(new ArrayList<StationDistanceDto>());
        
        mockMvc.perform(get("/route"))
                .andExpect(status().isNoContent());

        // 2. Fall: Erste Testkonstellation mit Stationen 0, 1, 2, 3
        List<StationDistanceDto> distances = new ArrayList<>();
       
        distances.add(new StationDistanceDto(0L, 1L, 10));
        distances.add(new StationDistanceDto(0L, 2L, 15));
        distances.add(new StationDistanceDto(0L, 3L, 20));
        distances.add(new StationDistanceDto(1L, 2L, 35));
        distances.add(new StationDistanceDto(1L, 3L, 15));
        distances.add(new StationDistanceDto(2L, 3L, 12));
       
        when(repo.findRelevantDistances()).thenReturn(distances);
     
        // Route berechnen und Ergebnisse (Gesamtlänge 52, Pfad: 0 -> 1 -> 3 -> 2 -> 0) prüfen
        mockMvc.perform(get("/route/calculate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.duration").value(52))
                .andExpect(jsonPath("$.Optimal_Edges[0].stationA").value(0))
                .andExpect(jsonPath("$.Optimal_Edges[1].stationA").value(1))
                .andExpect(jsonPath("$.Optimal_Edges[2].stationA").value(3))
                .andExpect(jsonPath("$.Optimal_Edges[3].stationA").value(2))
                .andExpect(jsonPath("$.Optimal_Edges[3].stationB").value(0));
        
        // 3. Fall: Zweite Testkonstellation (Verschobene Stations-IDs: 2, 3, 4, 5 bei identischen Distanzen)
        distances = new ArrayList<>();
       
        distances.add(new StationDistanceDto(2L, 3L, 10));
        distances.add(new StationDistanceDto(2L, 4L, 15));
        distances.add(new StationDistanceDto(2L, 5L, 20));
        distances.add(new StationDistanceDto(3L, 4L, 35));
        distances.add(new StationDistanceDto(3L, 5L, 15));
        distances.add(new StationDistanceDto(4L, 5L, 12));
       
        when(repo.findRelevantDistances()).thenReturn(distances);
     
        // Route berechnen und verschobene IDs (Gesamtlänge 52, Pfad: 2 -> 3 -> 5 -> 4 -> 2) prüfen
        mockMvc.perform(get("/route/calculate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.duration").value(52))
                .andExpect(jsonPath("$.Optimal_Edges[0].stationA").value(2))
                .andExpect(jsonPath("$.Optimal_Edges[1].stationA").value(3))
                .andExpect(jsonPath("$.Optimal_Edges[2].stationA").value(5))
                .andExpect(jsonPath("$.Optimal_Edges[3].stationA").value(4))
                .andExpect(jsonPath("$.Optimal_Edges[3].stationB").value(2));
    }
}
