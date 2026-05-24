/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pAnwendung.Repositorys;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import pAnwendung.Entitäten.Pickup_Station_Distance;


/**
 * CRUD Repo für Verbindungen von Stationen.
 * @author maxim
 */
public interface Pickup_Station_Distance_Repository extends CrudRepository<Pickup_Station_Distance, Long>{
    
    public record StationDistanceDto(
        Long stationA,
        Long stationB,
        Integer distance
) {}
    /**
     * Gibt alle Kanten eines Subgraphen der STationen wieder.
     * Der Subgraph enthält nur Stationen bei denen eine Bestellung vorliegt.
     * @return Kanten des Subgraphen.
     */
  @Query("""
    SELECT
        psd.stationA.station_number,
        psd.stationB.station_number,
        psd.distance
    FROM Pickup_Station_Distance psd
    WHERE EXISTS (
        SELECT po
        FROM Product_Order po
        WHERE po.client.order_pickup_station = psd.stationA
    )
    AND EXISTS (
        SELECT po
        FROM Product_Order po
        WHERE po.client.order_pickup_station = psd.stationB
    )
    ORDER BY psd.stationA.station_number,
            psd.stationB.station_number
""")
  List<StationDistanceDto> findRelevantDistances();
}
