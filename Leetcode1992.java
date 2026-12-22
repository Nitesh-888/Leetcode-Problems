import java.util.ArrayList;

public class Leetcode1992 {
    public static int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        boolean[][] visited=new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(land[i][j]==1 && !visited[i][j]){
                    visited[i][j]=true;
                    ArrayList<Integer> newList=new ArrayList<>();
                    newList.add(i);
                    newList.add(j);
                    int r=i;
                    int c=j;
                    while(c<n && land[i][c]!=0){
                        visited[i][c]=true;
                        c++;
                    }
                    int endCol=--c;
                    r++;
                    boolean isZero=false;
                    while(r<m){
                        for(int col=j; col<=endCol; col++){
                            if(land[r][col]==0){
                                newList.add(--r);
                                newList.add(endCol);
                                isZero=true;
                                break;
                            }
                            visited[r][col]=true;
                        }
                        if(isZero) break;
                        r++;
                    }
                    if(!isZero){
                        newList.add(--r);
                        newList.add(endCol);
                    }
                    list.add(newList);
                }
            }
        }
        int[][] ans=new int[list.size()][4];
        for(int i=0; i<list.size(); i++){
            ArrayList<Integer> curr=list.get(i);
            ans[i][0]=curr.get(0);
            ans[i][1]=curr.get(1);
            ans[i][2]=curr.get(2);
            ans[i][3]=curr.get(3);
        }
        return ans;
    }
    public static void printArr(int[][] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] land = new int[][]{{0}};
        printArr(findFarmland(land));
    }
}
