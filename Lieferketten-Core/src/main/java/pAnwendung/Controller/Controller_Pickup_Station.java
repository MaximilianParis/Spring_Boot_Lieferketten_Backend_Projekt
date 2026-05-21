/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Controller;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Services.Service_Interface;


/**
 *
 * @author maxim
 */
@RestController
@RequestMapping("/pickup_stations")
public class Controller_Pickup_Station {

      private final Service_Interface service_interface;

    public Controller_Pickup_Station(Service_Interface service_interface) {

        this.service_interface = service_interface;
    }

    @GetMapping("/{requestedId}")
    private ResponseEntity<Pickup_Station> find_By_Id(@PathVariable Long requestedId) {
        Pickup_Station pickup_station = service_interface.find_By_Id_Pickup_Station(requestedId);

        if (pickup_station != null) {
            return ResponseEntity.ok(pickup_station);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("")
    private ResponseEntity<Iterable<Pickup_Station>> get_All() {
        Iterable<Pickup_Station> pickup_stations = service_interface.get_All_Pickup_Station();
        if (pickup_stations.iterator().hasNext()) {
            return ResponseEntity.ok(pickup_stations);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping
    private ResponseEntity<Void> create_Pickup_Station(@RequestBody Pickup_Station new_pickup_station, UriComponentsBuilder ucb) {
        Long id = service_interface.create_Pickup_Station_Pickup_Station(new_pickup_station);

        URI location_of_new_product = ucb
                .path("pickup_stations/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location_of_new_product).build();
    }

    @DeleteMapping("/{requestedId}")
    private ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Pickup_Station(requestedId)) {

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
