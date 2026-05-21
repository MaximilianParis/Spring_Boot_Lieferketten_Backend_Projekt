/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.stereotype.Service;
import pAnwendung.Entitäten.Pickup_Station;
import pAnwendung.Entitäten.Pickup_Station_Distance;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository;
import pAnwendung.Repositorys.Pickup_Station_Repository;

/**
 *
 * @author maxim
 */
@Service
public class Service_Pickup_Station {

    private final Pickup_Station_Repository pickup_station_repository;
    private final Pickup_Station_Distance_Repository pickup_station_distance_repository;

    public Service_Pickup_Station(Pickup_Station_Repository pickup_station_repository, Pickup_Station_Distance_Repository pickup_station_distance_repository) {
        this.pickup_station_repository = pickup_station_repository;
        this.pickup_station_distance_repository = pickup_station_distance_repository;
    }

    private Pickup_Station save_Pickup_Station(Pickup_Station new_pickup_station) {

        Pickup_Station saved_pickup_station
                = pickup_station_repository.save(new_pickup_station);

        Iterable<Pickup_Station> stations
                = pickup_station_repository.findAll();

        List<Pickup_Station_Distance> newDistances = new ArrayList<>();

        for (Pickup_Station pk : stations) {

            if (!pk.getStation_number().equals(saved_pickup_station.getStation_number())) {

                newDistances.add(
                        new Pickup_Station_Distance(
                                pk,
                                saved_pickup_station,
                                ThreadLocalRandom.current().nextInt(0, 100)
                        )
                );
            }
        }

        if (!newDistances.isEmpty()) {
            pickup_station_distance_repository.saveAll(newDistances);
        }

        return saved_pickup_station;

    }

    public Pickup_Station find_By_Id(Long requestedId) {
        Pickup_Station pickup_station = pickup_station_repository
                .findById(requestedId)
                .orElse(null);
        return pickup_station;
    }

    public Iterable<Pickup_Station> get_All() {
        Iterable<Pickup_Station> pickup_stations = pickup_station_repository.findAll();
        return pickup_stations;
    }

    public Long create_Pickup_Station(Pickup_Station new_pickup_station) {
        Pickup_Station saved_pickup_station = save_Pickup_Station(new_pickup_station);

        return saved_pickup_station.getStation_number();
    }

    public boolean delete_By_Id(Long requestedId) {

        if (pickup_station_repository.existsById(requestedId)) {
            pickup_station_repository.deleteById(requestedId);
            return true;
        } else {
            return false;
        }
    }

}
