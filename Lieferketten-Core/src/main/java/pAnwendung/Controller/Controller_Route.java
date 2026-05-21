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
 */

@RestController
@RequestMapping("/route")
public class Controller_Route {
    
    private final Service_Interface service_interface;

    public Controller_Route(Service_Interface service_interface) {
        this.service_interface=service_interface;
    }
    
    
    @GetMapping("")
    private ResponseEntity<List<StationDistanceDto>> get_Graph() {
       List<StationDistanceDto> Graph=service_interface.get_Graph();
       if(!Graph.isEmpty())
           return ResponseEntity.ok(Graph);
       else
           return ResponseEntity.noContent().build();
           
    }
    
    @GetMapping("/calculate")
    private ResponseEntity<List<Integer>> calc_Route() {
       List<Integer> Path_Length_And_Path=service_interface.calculate_Route();
       if(!Path_Length_And_Path.isEmpty())
           return ResponseEntity.ok(Path_Length_And_Path);
       else
           return ResponseEntity.noContent().build();
           
    }
}
