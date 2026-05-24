/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository.StationDistanceDto;
import pAnwendung.Services.Service_Interface;



/**
 *
 * @author maxim
 *
 * Hier ist ein Controller implementiert für die Operationen Get und das berechnen von Routen für
 * das Ausliefern der Bestellungen an die Stationen der Kunden. Dieser Hängt von der Service Schicht
 * service_interface ab. Dabei wird die meiste Logik auf die Service Schicht
 * abgeschoben. So ist der Controller unabhängig vom Service.
 */

@RestController
@RequestMapping("/route")
public class Controller_Route {
      /** Interface für die Geschäftslogik */
    private final Service_Interface service_interface;
 /**
     * Konstruktor für die DI (Dependency Injection) des Service_Interface.
     *
     * @param service_interface Objekt einer implementierende Klasse des Service_Interface.
     */
    public Controller_Route(Service_Interface service_interface) {
        this.service_interface=service_interface;
    }
    
    /**
     * Hier werden alle Kanten des Graphen der Stationen zurückgegeben.
     *
     * @return Alle Kanten des Graphen der Stationen mit ok, falls keine Kante existiert gibt
     * es noContent zurück.
     */
    @GetMapping("")
    private ResponseEntity<List<StationDistanceDto>> get_Graph() {
       List<StationDistanceDto> Graph=service_interface.get_Graph();
       if(!Graph.isEmpty())
           return ResponseEntity.ok(Graph);
       else
           return ResponseEntity.noContent().build();
           
    }
    
     /**
     * Hier wird die Route für das Ausliefern der Bestellungen zu den Stationen an den CLient übergeben.
     *
     * @return Alle Stationen in der Reihenfolge in welcher diese mit minimalen Kosten besucht werden können,
     * falls keine Kante existiert gibt es noContent zurück.
     */
    @GetMapping("/calculate")
    private ResponseEntity<List<Integer>> calc_Route() {
       List<Integer> Path_Length_And_Path=service_interface.calculate_Route();
       if(!Path_Length_And_Path.isEmpty())
           return ResponseEntity.ok(Path_Length_And_Path);
       else
           return ResponseEntity.noContent().build();
           
    }
}
