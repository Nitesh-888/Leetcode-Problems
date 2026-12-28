public class Leetcode1266 {
    public int minTimeToVisitAllPoints(int[][] points) {
        int x=points[0][0];
        int y=points[0][1];
        int minTime=0;
        for(int i=1; i<points.length; i++){
            int diffX=Math.abs(points[i][0]-x);
            int diffY=Math.abs(points[i][1]-y);
            minTime+=Math.max(diffX, diffY);
            x=points[i][0];
            y=points[i][1];
        }
        return minTime;
    }
}
