class Solution {
    List<Integer> Land(int[][]land, boolean vis[][], int r, int c){
        List<Integer> li =  new ArrayList<>();
        int i=r,j=c,k=c;
        while(j>=0&&land[r][j]==1){
            j--;
        }
        li.add(r);
        li.add(j+1);
        while(k<land[0].length&&land[r][k]==1){
            k++;
        }
        
        while(i<land.length&&land[i][c]==1){
            i++;
        }
        li.add(i-1);
        li.add(k-1);
        for(int a = r;a<i;a++){
            for(int b=j+1;b<k;b++){
                vis[a][b] = true;
            }
        }

        return li;

    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n =  land[0].length;
        boolean[][] vis = new boolean[m][n];
        List<List<Integer>> ans =new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]||land[i][j]==0) continue;
                ans.add(Land(land,vis,i,j));
            }
        }
       
        int size = ans.size();
        int[][] res = new int[size][4];
        if(ans.isEmpty()) return res;
        for(int i = 0;i<size;i++){
            for(int j=0;j<4;j++){
                res[i][j] = ans.get(i).get(j);
            }                
        }

        return res;
    }
}