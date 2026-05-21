/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository;
import pAnwendung.Repositorys.Pickup_Station_Distance_Repository.StationDistanceDto;

/**
 *
 * @author maxim
 */
@Service
public class Service_Route_Calculator {

    private final Pickup_Station_Distance_Repository pickup_station_distance_repository;

    public Service_Route_Calculator(Pickup_Station_Distance_Repository pickup_station_distance_repository) {
        this.pickup_station_distance_repository = pickup_station_distance_repository;
    }

    public List<StationDistanceDto> get_Graph() {
        List<StationDistanceDto> stations = pickup_station_distance_repository.findRelevantDistances();
        return stations;
    }

    public List<Integer> calculate_Route() {
        List<StationDistanceDto> stations = pickup_station_distance_repository.findRelevantDistances();
        if (!stations.isEmpty()) {

            int n = 1;

            Long cur_station = stations.get(0).stationA();
            int size = stations.size();

            for (int i = 0; i < size; i++, n++) {
                if (!stations.get(i).stationA().equals(cur_station)) {
                    break;
                }
            }

            int[] backtransform = new int[n];
            backtransform[0] = stations.get(0).stationA().intValue();
            for (int i = 0; i < n - 1; i++) {
                backtransform[i + 1] = stations.get(i).stationB().intValue();
            }

            int[][] matrix = new int[n][n];

            for (int i = 0, index = 0; i < n; i++) {

                for (int j = i + 1; j < n; j++, index++) {
                    matrix[i][j] = stations.get(index).distance();
                    matrix[j][i] = stations.get(index).distance();
                }

            }

            int[] path = Algorithms.tsp_solver(matrix, n);

            for (int i = 1; i <= n + 1; i++) {
                path[i] = backtransform[path[i]];
            }

            return Arrays.stream(path).boxed().toList();
        }

        return new ArrayList();
    }
}
