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
 *
 * @author maxim
 */
@SpringBootTest
@AutoConfigureMockMvc 
public class REST_Route_Test {
    
    @Autowired
    private MockMvc mockMvc;
                
    @MockitoBean
    private Pickup_Station_Distance_Repository repo;
    
    @Test
    void test_get_Graph() throws Exception {
        
         when(repo.findRelevantDistances()).thenReturn(new ArrayList<StationDistanceDto>());
        
         mockMvc.perform(get("/route"))
                .andExpect(status().isNoContent());

        List<StationDistanceDto> distances=new ArrayList();
       
        int[][] matrix1 = {
            { 0, 10, 15, 20},
            {10,  0, 35, 15},
            {15, 35,  0, 12},
            {20, 15, 12,  0}
        };
        
        distances.add(new StationDistanceDto(0L,1L,10));
        distances.add(new StationDistanceDto(0L,2L,15));
        distances.add(new StationDistanceDto(0L,3L,20));
        
        distances.add(new StationDistanceDto(1L,2L,35));
        distances.add(new StationDistanceDto(1L,3L,15));
        
        distances.add(new StationDistanceDto(2L,3L,12));
       
        
        when(repo.findRelevantDistances()).thenReturn(distances);
     
        mockMvc.perform(get("/route"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].stationA").value(0))
                .andExpect(jsonPath("$[1].stationA").value(0))
                .andExpect(jsonPath("$[2].stationA").value(0))
                .andExpect(jsonPath("$[3].stationA").value(1))
                .andExpect(jsonPath("$[4].stationA").value(1))
                .andExpect(jsonPath("$[5].stationA").value(2));

        
    }
    
    @Test
    void test_Calc_Route() throws Exception {
        
         when(repo.findRelevantDistances()).thenReturn(new ArrayList<StationDistanceDto>());
        
         mockMvc.perform(get("/route"))
                .andExpect(status().isNoContent());

        List<StationDistanceDto> distances=new ArrayList();
       
       // int[][] matrix1 = {
        //    { 0, 10, 15, 20},
        //    {10,  0, 35, 15},
         //   {15, 35,  0, 12},
         //   {20, 15, 12,  0}
        //};
        
        distances.add(new StationDistanceDto(0L,1L,10));
        distances.add(new StationDistanceDto(0L,2L,15));
        distances.add(new StationDistanceDto(0L,3L,20));
        
        distances.add(new StationDistanceDto(1L,2L,35));
        distances.add(new StationDistanceDto(1L,3L,15));
        
        distances.add(new StationDistanceDto(2L,3L,12));
       
        
        when(repo.findRelevantDistances()).thenReturn(distances);
     
        mockMvc.perform(get("/route/calculate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(52))
                .andExpect(jsonPath("$[1]").value(0))
                .andExpect(jsonPath("$[2]").value(1))
                .andExpect(jsonPath("$[3]").value(3))
                .andExpect(jsonPath("$[4]").value(2))
                .andExpect(jsonPath("$[5]").value(0));
        
        
        distances=new ArrayList();
       
        
        
        distances.add(new StationDistanceDto(2L,3L,10));
        distances.add(new StationDistanceDto(2L,4L,15));
        distances.add(new StationDistanceDto(2L,5L,20));
        
        distances.add(new StationDistanceDto(3L,4L,35));
        distances.add(new StationDistanceDto(3L,5L,15));
        
        distances.add(new StationDistanceDto(4L,5L,12));
       
        
        when(repo.findRelevantDistances()).thenReturn(distances);
     
        mockMvc.perform(get("/route/calculate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(52))
                .andExpect(jsonPath("$[1]").value(2))
                .andExpect(jsonPath("$[2]").value(3))
                .andExpect(jsonPath("$[3]").value(5))
                .andExpect(jsonPath("$[4]").value(4))
                .andExpect(jsonPath("$[5]").value(2));

        
    }

    
}
