package pAnwendung;

import pAnwendung.Services.Algorithms;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.concurrent.ThreadLocalRandom;


public class Tsp_Test {
    @Test 
    public void Test_tsp() {
        
        int n1 = 4;
        int[][] matrix1 = {
            { 0, 10, 15, 20},
            {10,  0, 35, 15},
            {15, 35,  0, 12},
            {20, 15, 12,  0}
        };
      
        assertEquals((int)52,Algorithms.tsp_solver(matrix1, n1)[0]);
       
        int n2 = 4;
        int[][] matrix2 = {
            { 0, 10, 15, 20},
            { 5,  0,  9, 10},
            { 6, 13,  0, 12},
            { 8,  8,  9,  0}
        };
        
       assertEquals((int)35,Algorithms.tsp_solver(matrix2, n2)[0]);
       
        int n3 = 5;
        int[][] matrix3 = {
            { 0, 25, 15, 12, 30},
            {25,  0, 20, 12, 13},
            {15, 20,  0, 35,  5},
            {12, 12, 35,  0, 22},
            {30, 13,  5, 22,  0}
        };
        
        assertEquals((int)57,Algorithms.tsp_solver(matrix3, n3)[0]);
        
        
        int n4 = 1;
        int[][] matrix4 = {
            { 0}
           
        };
        
       assertEquals((int)0,Algorithms.tsp_solver(matrix4, n4)[0]);
        
        int n5 = 2;
        int[][] matrix5 = {
            { 0,10},
            {10,0}
           
        };
        
       assertEquals((int)20,Algorithms.tsp_solver(matrix5, n5)[0]);
        
        
        for(int t=0;t<100;t++){
            int n = ThreadLocalRandom.current().nextInt(4, 12);
            int[][] matrix=new int[n][n];
            List<List<Integer>> matrix_list = new ArrayList<>();
            for(int i=0;i<n;i++){
                List<Integer> row = new ArrayList<>();
                for(int j=0;j<n;j++){
                    matrix[i][j]=ThreadLocalRandom.current().nextInt(0, 100);
                    row.add(matrix[i][j]);
                }
                matrix_list.add(row);
            }
          
           assertEquals(heldKarpAlgorithm(matrix_list).cost,Algorithms.tsp_solver(matrix, n)[0]);
        }
        
         
       
    }
    
    private static Result heldKarpAlgorithm(List<List<Integer>> distances) {
	    final int subsetCount = 1 << distances.size();                    
	    final int INFINITY = Integer.MAX_VALUE / 4;

	    // dp.get(mask).get(j) = minimum cost to start at 0, visit exactly the cities in the mask, and end at city j
	    List<List<Integer>> dp = IntStream.range(0, subsetCount).boxed()
	    	.map( i -> new ArrayList<Integer>(Collections.nCopies(distances.size(), INFINITY)) )
	    	.collect(Collectors.toList());
	    
	    // parents.get(mask).get(j) = best predecessor of j in the optimal path from mask to j
	    List<List<Integer>> parents = IntStream.range(0, subsetCount).boxed()
	    	.map( i -> new ArrayList<Integer>(Collections.nCopies(distances.size(), -1)) )
	    	.collect(Collectors.toList());
	    
	    dp.get(1).set(0, 0); // Set the base case which is mask = 1 << 0, at city 0, with cost = 0

	    // Build up dp table
	    for ( int mask = 1; mask < subsetCount; mask++ ) {
	        if ( ( mask & 1 ) == 0 ) {
	        	continue; // City 0 is always included in the tour
	        }
	        
	        for ( int j = 1; j < distances.size(); j++ ) {
	            if ( ( mask & ( 1 << j ) ) == 0 ) {
	            	continue; // City j is not in this subset
	            }
	            
	            final int previousMask = mask ^ ( 1 << j );
	            // Attempt to travel to city j from city k in the previousMask
	            for ( int k = 0; k < distances.size(); k++ ) {
	                if ( ( previousMask & ( 1 << k ) ) > 0 ) {
	                    final int cost = dp.get(previousMask).get(k) + distances.get(k).get(j);
	                    if ( cost < dp.get(mask).get(j) ) {
	                        dp.get(mask).set(j, cost);
	                        parents.get(mask).set(j, k);
	                    }
	                }
	            }
	        }
	    }
	        
        // Complete the tour by returning to city 0
        final int fullMask = subsetCount - 1;
        int minimumCost = INFINITY;
        int lastCity = 0;
        for ( int j = 1; j < distances.size(); j++ ) {
            final int cost = dp.get(fullMask).get(j) + distances.get(j).get(0);
            if ( cost < minimumCost ) {
                minimumCost = cost;
                lastCity = j;
            }
        }
        
        // Construct the optimal tour
        List<Integer> tour = new ArrayList<Integer>(distances.size() + 1);
        int tourMask = fullMask;
        int currentCity = lastCity;
        // Backtrack until city 0 is reached
        while ( currentCity != 0 ) {
            tour.add(currentCity);
            final int parent = parents.get(tourMask).get(currentCity);
            tourMask ^= ( 1 << currentCity );
            currentCity = parent;
        }
      
        tour.add(0); // Include the start city 0
        Collections.reverse(tour);
        tour.add(0); // Return to the start city 0	       
    
        return new Result(minimumCost, tour);
	}
    
    private record Result(int cost, List<Integer> tour) {}
}
