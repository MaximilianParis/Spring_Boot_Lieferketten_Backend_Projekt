package pAnwendung.Services;

import java.util.Arrays;

/**
 * Diese Utility-Klasse stellt mathematische und kombinatorische Algorithmen bereit.
 * Der Fokus liegt auf der exakten Lösung des Traveling-Salesman-Problems (TSP).
 *
 * @author maxim
 */
public class Algorithms {

    /**
     * Löst das Traveling-Salesman-Problem (TSP) exakt mithilfe von Dynamischer Programmierung 
     * (Held-Karp-Algorithmus) und Bitmaskierung.
     * <p>
     * Das erste Element des Rückgabe-Arrays (Index 0) enthält die Gesamtlänge der optimalen Route.
     * Die nachfolgenden Elemente (Index 1 bis n+1) repräsentieren die Reihenfolge der besuchten Knoten,
     * beginnend und endend bei Knoten 0.
     * </p>
     *
     * @param distanz_matrix eine quadratische Matrix, die die Distanzen zwischen den Knoten enthält
     * @param n              die Anzahl der zu besuchenden Knoten
     * @return ein int-Array, bei dem Index 0 die Gesamtdistanz hält und die restlichen Indizes den Pfad beschreiben
     */
    public static int[] tsp_solver(int[][] distanz_matrix, int n) {
        
        // Sonderfall: Nur 1 Station vorhanden
        if (n == 1) {
            return new int[2];
        }
        
        // Sonderfall: Genau 2 Stationen vorhanden (Hin- und Rückweg)
        if (n == 2) {
            int[] path = new int[4];
            path[2] = 1;
            path[0] = distanz_matrix[0][1] + distanz_matrix[1][0];
            return path;
        }
        
        // Allokation des Zustandsraums (Größe basiert auf Kombinationen der Bitmasken und Endknoten)
        int cnt_S_e_space = n * (2 << (n - 1));
        int dp_S_e[] = new int[cnt_S_e_space];
        int dp_backtrack_index[] = new int[cnt_S_e_space];
        int dp_backtrack_node[] = new int[cnt_S_e_space];

        // DP-Array mit einem hohen Standardwert (unendlich/Infinity) initialisieren
        Arrays.fill(dp_S_e, (int) 1e9);

        // Basisfall: Distanzen vom Startknoten (0) zu allen anderen Knoten i setzen
        for (int i = 1; i < n; i++) {
            int index = 0 | (i << (n - 1));
            dp_S_e[index] = distanz_matrix[0][i];
        }
        
        int start_mask = 1;
        int limit = 1 << (n - 1);
        int res = (int) 1e9;
        int min_index = -1;
        int min_node = -1;
        
        // Iteration über ansteigende Teilmengengrößen (Subsets) von Knoten
        for (int size_S = 1; size_S < n - 1; size_S++) {
            int mask_S = start_mask;
            
            // Schleife läuft über alle gültigen Bitmasken der aktuellen Teilmengengröße
            while (mask_S < limit) {

                for (int j = 0; j < n - 1; j++) {
                    // Falls Knoten j noch nicht in der aktuellen Maske enthalten ist
                    if ((mask_S & (1 << j)) == 0) {
                        for (int k = 0; k < n - 1; k++) {
                            // Falls Knoten k in der Maske liegt und sich von j unterscheidet
                            if ((mask_S & (1 << k)) != 0 && j != k) {
                                int S_e_index = mask_S + ((j + 1) << (n - 1));
                                int target_index = mask_S - (1 << k) + ((k + 1) << (n - 1));
                                int target_value = distanz_matrix[k + 1][j + 1] + dp_S_e[target_index];
                                
                                // Zustand aktualisieren, falls ein kürzerer Weg gefunden wurde
                                if (dp_S_e[S_e_index] > target_value) {
                                    dp_S_e[S_e_index] = target_value;
                                    dp_backtrack_index[S_e_index] = target_index;
                                    dp_backtrack_node[S_e_index] = k + 1;
                                }
                                
                                // Bei der letzten Teilmenge den Rückweg zum Startknoten (0) einberechnen
                                if (size_S == n - 2 && res > target_value + distanz_matrix[j + 1][0]) {
                                    res = target_value + distanz_matrix[j + 1][0];
                                    min_index = S_e_index;
                                    min_node = j + 1;
                                }
                            }
                        }
                    }
                }
                
                // Gosper's Hack: Generiert effizient die nächste Bitmaske mit exakt 'size_S' gesetzten Bits
                int c = mask_S & -mask_S;       
                int r = mask_S + c;           
                mask_S = (((r ^ mask_S) >> 2) / c) | r; 
            }
            // Startmaske für die nächstgrößere Teilmenge hochstufen
            start_mask = start_mask + (1 << size_S);
        }
        
        // Rekonstruktion des optimalen Pfades (Backtracking)
        int path[] = new int[n + 2];
        int cur_index = min_index;
        int cur_node = min_node;
        
        for (int i = 0; i < n - 1; i++) {
            path[n - i] = cur_node;
            cur_node = dp_backtrack_node[cur_index];
            cur_index = dp_backtrack_index[cur_index];
        }
        
        // Pfad-Metadaten setzen
        path[1] = 0;      // Startknoten ist immer 0
        path[n + 1] = 0;  // Endknoten ist immer 0 (Rundreise)
        path[0] = res;    // Index 0 speichert die berechnete Gesamtdistanz
        
        return path;
    }
}
