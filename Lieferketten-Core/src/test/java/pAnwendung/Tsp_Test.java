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

/**
 * Unit-Test für den TSP-Solver (Traveling-Salesman-Problem) der Anwendung.
 * Validiert die mathematische Korrektheit des Algorithmus sowohl durch feste, 
 * bekannte Distanzmatrizen (Sonderfälle inclusive) als auch über randomisierte 
 * Differential-Tests gegen eine verifizierte Referenzimplementierung.
 *
 * @author maxim
 */
public class Tsp_Test {

    /**
     * Führt eine Reihe von Testfällen gegen den TSP-Solver aus.
     * <p>
     * Die Methode deckt folgende Szenarien ab:
     * <ul>
     *   <li>Symmetrische Standardmatrizen (Größe 4 und 5)</li>
     *   <li>Asymmetrische Matrix (Größe 4)</li>
     *   <li>Randfälle / Edge Cases (Größe 1 und Größe 2)</li>
     *   <li>Fuzz-Testing: 100 zufällige Matrizen (Größe 4 bis 11) im direkten Vergleich mit einer Referenzmethode</li>
     * </ul>
     * </p>
     */
    @Test 
    public void Test_tsp() {
        
        // =========================================================================
        // TESTFALL 1: Symmetrische Matrix (4 Knoten, Erwartete Kosten: 52)
        // =========================================================================
        int n1 = 4;
        int[][] matrix1 = {
            { 0, 10, 15, 20},
            {10,  0, 35, 15},
            {15, 35,  0, 12},
            {20, 15, 12,  0}
        };
        assertEquals((int)52, Algorithms.tsp_solver(matrix1, n1)[0]);
       
        // =========================================================================
        // TESTFALL 2: Asymmetrische Matrix (4 Knoten, Erwartete Kosten: 35)
        // =========================================================================
        int n2 = 4;
        int[][] matrix2 = {
            { 0, 10, 15, 20},
            { 5,  0,  9, 10},
            { 6, 13,  0, 12},
            { 8,  8,  9,  0}
        };
        assertEquals((int)35, Algorithms.tsp_solver(matrix2, n2)[0]);
       
        // =========================================================================
        // TESTFALL 3: Größere symmetrische Matrix (5 Knoten, Erwartete Kosten: 57)
        // =========================================================================
        int n3 = 5;
        int[][] matrix3 = {
            { 0, 25, 15, 12, 30},
            {25,  0, 20, 12, 13},
            {15, 20,  0, 35,  5},
            {12, 12, 35,  0, 22},
            {30, 13,  5, 22,  0}
        };
        assertEquals((int)57, Algorithms.tsp_solver(matrix3, n3)[0]);
        
        // =========================================================================
        // TESTFALL 4: Edge Case - 1 einziger Knoten (Erwartete Kosten: 0)
        // =========================================================================
        int n4 = 1;
        int[][] matrix4 = {
            { 0}
        };
        assertEquals((int)0, Algorithms.tsp_solver(matrix4, n4)[0]);
        
        // =========================================================================
        // TESTFALL 5: Edge Case - 2 Knoten mit Hin- und Rückweg (Erwartete Kosten: 20)
        // =========================================================================
        int n5 = 2;
        int[][] matrix5 = {
            { 0, 10},
            {10,  0}
        };
        assertEquals((int)20, Algorithms.tsp_solver(matrix5, n5)[0]);
        
        // =========================================================================
        // 6. DIFFERENTIAL-TESTING (FUZZING): 100 zufällige Durchläufe
        // =========================================================================
        for (int t = 0; t < 100; t++) {
            // Zufällige Dimension bestimmen (4 bis 11 Knoten)
            int n = ThreadLocalRandom.current().nextInt(4, 12);
            int[][] matrix = new int[n][n];
            List<List<Integer>> matrix_list = new ArrayList<>();
            
            // Zufällige Matrix-Befüllung (Kostenwerte von 0 bis 99)
            for (int i = 0; i < n; i++) {
                List<Integer> row = new ArrayList<>();
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = ThreadLocalRandom.current().nextInt(0, 100);
                    row.add(matrix[i][j]);
                }
                matrix_list.add(row);
            }
          
            // Abgleich der minimalen Pfadkosten zwischen beiden Algorithmen
            assertEquals(heldKarpAlgorithm(matrix_list).cost, Algorithms.tsp_solver(matrix, n)[0]);
        }
    }
    
    /**
     * Referenzimplementierung des Held-Karp-Algorithmus zur sequenziellen Validierung.
     * Nutzt objektorientierte Listen-Strukturen anstelle von flachen Bit-Arrays zur 
     * Zustandshaltung, um eine fehlerfreie algorithmische Gegenprobe zu erlauben.
     *
     * @param distances die Distanzmatrix in Form verschachtelter Listen
     * @return ein {@link Result}-Objekt, das die Gesamtkosten und die Tour beinhaltet
     */
    private static Result heldKarpAlgorithm(List<List<Integer>> distances) {
	    final int subsetCount = 1 << distances.size();                    
	    final int INFINITY = Integer.MAX_VALUE / 4;

	    // dp-Tabelle initialisieren
	    List<List<Integer>> dp = IntStream.range(0, subsetCount).boxed()
	    	.map( i -> new ArrayList<Integer>(Collections.nCopies(distances.size(), INFINITY)) )
	    	.collect(Collectors.toList());
	    
	    // Backtracking-Tabelle initialisieren
	    List<List<Integer>> parents = IntStream.range(0, subsetCount).boxed()
	    	.map( i -> new ArrayList<Integer>(Collections.nCopies(distances.size(), -1)) )
	    	.collect(Collectors.toList());
	    
	    // Basisfall definieren: Start bei Stadt 0 mit Kosten 0
	    dp.get(1).set(0, 0); 

	    // Dynamische Programmierung über alle Bitmasken-Teilmengen hinweg aufbauen
	    for ( int mask = 1; mask < subsetCount; mask++ ) {
	        if ( ( mask & 1 ) == 0 ) {
	        	continue; // Stadt 0 muss immer Teil der Tour sein
	        }
	        
	        for ( int j = 1; j < distances.size(); j++ ) {
	            if ( ( mask & ( 1 << j ) ) == 0 ) {
	            	continue; // Stadt j ist in dieser Teilmenge nicht enthalten
	            }
	            
	            final int previousMask = mask ^ ( 1 << j );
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
	        
        // Rundreise abschließen durch Rückkehr zu Stadt 0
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
        
        // Optimalen Pfad über Backtracking auslesen
        List<Integer> tour = new ArrayList<Integer>(distances.size() + 1);
        int tourMask = fullMask;
        int currentCity = lastCity;
        
        while ( currentCity != 0 ) {
            tour.add(currentCity);
            final int parent = parents.get(tourMask).get(currentCity);
            tourMask ^= ( 1 << currentCity );
            currentCity = parent;
        }
      
        tour.add(0); 
        Collections.reverse(tour);
        tour.add(0); 	       
    
        return new Result(minimumCost, tour);
	}
    
    /**
     * Kompakte Record-Struktur zur Abkapselung des Berechnungsergebnisses für die Referenzmethode.
     *
     * @param cost die minimal berechneten Gesamtkosten der Rundreise
     * @param tour die geordnete Reihenfolge der besuchten Städte-IDs
     */
    private record Result(int cost, List<Integer> tour) {}
}
