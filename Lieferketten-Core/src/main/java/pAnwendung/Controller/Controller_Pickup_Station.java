
package pAnwendung.Controller;

import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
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


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author maxim
 *
 * Hier ist ein Controller implementiert für die Operationen Get,Post,Delete für
 * Stationen. Dieser Hängt von der Service Schicht service_interface ab. Dabei
 * wird die meiste Logik auf die Service Schicht abgeschoben. So ist der
 * Controller unabhängig vom Service.
 */
@RestController
@RequestMapping("/pickup_stations")
@CrossOrigin(origins = "http://localhost:5173")
public class Controller_Pickup_Station {

    /**
     * Interface für die Geschäftslogik
     */
    private final Service_Interface service_interface;

    /**
     * Konstruktor für die DI (Dependency Injection) des Service_Interface.
     *
     * @param service_interface Objekt einer implementierende Klasse des
     * Service_Interface.
     */
    public Controller_Pickup_Station(Service_Interface service_interface) {

        this.service_interface = service_interface;
    }

    /**
     * Die Methode sucht nach einer Station, diese ist über die PathVariable
     * requestedId im Pfad spezifiziert und gibt diese zurück.
     *
     * @param requestedId id von einer Station.
     * @return Falls die requestedId exitsiert wird die Station zurückgegeben
     * mit Status ok sonst wird notFound zurückgegeben.
     */
    @GetMapping("/{requestedId}")
    public ResponseEntity<Pickup_Station> find_By_Id(@PathVariable Long requestedId) {
        Pickup_Station pickup_station = service_interface.find_By_Id_Pickup_Station(requestedId);

        if (pickup_station != null) {
            return ResponseEntity.ok(pickup_station);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Hier werden alle Stationen zurückgegeben.
     *
     * @return Alle Bestellungen mit ok, falls keine Station existiert gibt es
     * noContent zurück.
     */
    @GetMapping("")
    public ResponseEntity<Iterable<Pickup_Station>> get_All() {
        Iterable<Pickup_Station> pickup_stations = service_interface.get_All_Pickup_Station();
        if (pickup_stations.iterator().hasNext()) {
            return ResponseEntity.ok(pickup_stations);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    /**
     * Diese Methode lässt sich eine Station von der Service Schicht erstellen
     * und schickt diese an den Client. Dabei wird nur die Nummer der Station
     * von der Service Schicht an den Controller übergeben, so weiß der
     * Controller so wenig wie möglich über die Service Schicht.
     *
     * @param new_order_request_dto Neues objekt vom Typ Station welches den
     * Namen angibt.
     * @param ucb Das ist ein Uri-Builder. Damit der Client später die Station
     * abfragen kann, wird der Pfad in die Antwort der Methode eingefügt.
     * @return Status created mit dem Ort der neuen Station.
     */
    @PostMapping
    public ResponseEntity<Void> create_Pickup_Station(@RequestBody Pickup_Station new_pickup_station, UriComponentsBuilder ucb) {
        Long id = service_interface.create_Pickup_Station_Pickup_Station(new_pickup_station);

        URI location_of_new_product = ucb
                .path("pickup_stations/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location_of_new_product).build();
    }

    /**
     * Mit dieser Funktion lassen sich Stationen löschen.
     *
     * @param requestedId id von einer Bestellung.
     * @return gibt noContent zurück falls es eine Stationen mit der Nummer
     * gibt, sonst wird der Client darüber informiert, dass es keine Stationen
     * mit der Nummer gibt.
     */
    @DeleteMapping("/{requestedId}")
    public ResponseEntity<Void> delete_By_Id(@PathVariable Long requestedId) {

        if (service_interface.delete_By_Id_Pickup_Station(requestedId)) {

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
