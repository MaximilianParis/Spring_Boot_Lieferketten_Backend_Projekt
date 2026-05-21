package pAnwendung.Services;

import java.util.Arrays;

public class Algorithms {

    

    public static int[] tsp_solver(int[][] distanz_matrix, int n) {
        
        if(n==1){
            return new int[2];
        }
        
        if(n==2){
            int[] path=new int[4];
            path[2]=1;
            path[0]=distanz_matrix[0][1]+distanz_matrix[1][0];
            return path;
        }
        
       
        int cnt_S_e_space = n * (2 << (n - 1));
        int dp_S_e[] = new int[cnt_S_e_space];
        int dp_backtrack_index[] = new int[cnt_S_e_space];
        int dp_backtrack_node[] = new int[cnt_S_e_space];

        
        Arrays.fill(dp_S_e, (int)1e9);

        for (int i = 1; i < n; i++) {
            int index = 0 | (i << (n - 1));
            dp_S_e[index] = distanz_matrix[0][i];
        }
        int start_mask = 1;
        int limit = 1 << (n-1);
        int res = (int) 1e9;
        int min_index = -1;
        int min_node=-1;
        for (int size_S = 1; size_S < n - 1; size_S++) {
            int mask_S = start_mask;
            while (mask_S < limit) {
               

                for (int j = 0; j < n-1; j++) {
                    if ((mask_S & (1 << j)) == 0) {
                        for (int k = 0; k < n-1; k++) {
                            if ((mask_S & (1 << k)) != 0 && j!=k) {
                                int S_e_index = mask_S + ((j+1) << (n - 1));
                                int target_index = mask_S - (1 << k) + ((k+1)<<(n-1));
                                int target_value = distanz_matrix[k+1][j+1] + dp_S_e[target_index];
                                if (dp_S_e[S_e_index] > target_value) {
                                    dp_S_e[S_e_index] = target_value;
                                    dp_backtrack_index[S_e_index]=target_index;
                                    dp_backtrack_node[S_e_index]=k+1;
                                    
                                }
                                
                                if (size_S == n - 2 && res > target_value+distanz_matrix[j+1][0]) {
                                        res = target_value+distanz_matrix[j+1][0];
                                        min_index = S_e_index;
                                        min_node=j+1;
                                    }
                            }
                        }
                    }
                }
                
                int c = mask_S & -mask_S;       
                int r = mask_S + c;           
                mask_S = (((r ^ mask_S) >> 2) / c) | r; 
            }
            start_mask = start_mask + (1 << size_S);
        }
        
        int path[]=new int[n+2];
        int cur_index=min_index;
        int cur_node=min_node;
        for(int i=0;i<n-1;i++){
            path[n-i]=cur_node;
            cur_node=dp_backtrack_node[cur_index];
            cur_index=dp_backtrack_index[cur_index];
        }
        
        path[1]=0;
        path[n+1]=0;
        path[0]=res;
        
        return path;
    }
}
