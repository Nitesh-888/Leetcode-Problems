public class Leetcode832 {
    public int[][] flipAndInvertImage(int[][] image) {
        int m=image.length;
        int n=image[0].length;
        for(int i=0; i<m; i++){
            int st=0, end=n-1;
            while (end>=st) {
                int temp=image[i][st];
                image[i][st]=image[i][end]^1;
                image[i][end]=temp^1;
                st++;
                end--;
            }
        }
        return image;
    }
}
