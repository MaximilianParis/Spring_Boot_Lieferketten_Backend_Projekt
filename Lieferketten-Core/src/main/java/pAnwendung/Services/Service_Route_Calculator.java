/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import pAnwendung.Controller.Controller_Route.Route_Calc_Response_Dto;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository.StationDistanceDto;

/**
 * Dieser Service berechnet die optimale Route zwischen den Abholstationen.
 * Er lädt die Distanzdaten aus der Datenbank, baut eine Adjazenzmatrix auf 
 * und löst das Traveling-Salesman-Problem (TSP) über eine Algorithmen-Klasse.
 *
 * @author maxim
 */
@Service
public class Service_Route_Calculator {

    /** Repository für den Zugriff auf die Distanzdaten zwischen den Stationen. */
    private final Pickup_Station_Distance_Repository pickup_station_distance_repository;

    /**
     * Konstruktor für die DI (Dependency Injection) des Distanz-Repositories.
     *
     * @param pickup_station_distance_repository das Repository für Stationsdistanzen
     */
    public Service_Route_Calculator(Pickup_Station_Distance_Repository pickup_station_distance_repository) {
        this.pickup_station_distance_repository = pickup_station_distance_repository;
    }

    /**
     * Ruft den vollständigen Graphen aller relevanten Stationsdistanzen ab.
     *
     * @return eine Liste von DTOs, die die Distanzen zwischen Stationspaaren repräsentieren
     */
    public List<StationDistanceDto> get_Graph() {
        List<StationDistanceDto> stations = pickup_station_distance_repository.findRelevantDistances();
        return stations;
    }

    /**
     * Berechnet die optimale Rundreise (TSP) über alle relevanten Abholstationen.
     * <p>
     * Die Methode transformiert die flache Liste aus der Datenbank in eine quadratische 
     * Distanzmatrix, übergibt diese an den TSP-Solver und transformiert die resultierenden 
     * Indizes wieder zurück in die echten Stationsnummern.
     * </p>
     *
     * @return eine Liste von Ganzzahlen (IDs/Stationsnummern), die die optimale Reihenfolge der Route darstellen
     */
    public Route_Calc_Response_Dto calculate_Route() {
        List<StationDistanceDto> stations = pickup_station_distance_repository.findRelevantDistances();
        if (!stations.isEmpty()) {

            int n = 1;

            Long cur_station = stations.get(0).stationA();
            int size = stations.size();

            // Bestimmung der Anzahl der eindeutigen Stationen (n)
            for (int i = 0; i < size; i++, n++) {
                if (!stations.get(i).stationA().equals(cur_station)) {
                    break;
                }
            }

            // Mapping-Array für die Rücktransformation von Matrix-Indizes zu echten IDs
            int[] backtransform = new int[n];
            backtransform[0] = stations.get(0).stationA().intValue();
            for (int i = 0; i < n - 1; i++) {
                backtransform[i + 1] = stations.get(i).stationB().intValue();
            }

            // Erstellung der symmetrischen Distanzmatrix für den TSP-Algorithmus
            int[][] matrix = new int[n][n];

            for (int i = 0, index = 0; i < n; i++) {

                for (int j = i + 1; j < n; j++, index++) {
                    matrix[i][j] = stations.get(index).distance();
                    matrix[j][i] = stations.get(index).distance();
                }

            }

            // Ausführen des TSP-Solvers
            int[] path = Algorithms.tsp_solver(matrix, n);
                       
            ArrayList<StationDistanceDto> Used_Edges= new ArrayList(n);
            
            for(int i=2;i<=n+1;i++){
                Long stationA=(long)(backtransform[path[i-1]]);
                Long stationB=(long)(backtransform[path[i]]);
                StationDistanceDto cur= new StationDistanceDto(stationA,stationB,matrix[path[i-1]][path[i]]);
                Used_Edges.add(cur);
            }

            return new Route_Calc_Response_Dto((long)path[0],Used_Edges);
        }

        return new Route_Calc_Response_Dto((long)-1,new ArrayList());
    }
     
}
