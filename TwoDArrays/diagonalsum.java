package TwoDArrays;

public class diagonalsum {
    public static void diagonalSum(int matrix[][]){
        int sum = 0;
        int n = matrix.length;
        int m = matrix[0].length;

        while(n==m){
            for(int i=0;i<n;i++){
                sum+=matrix[i][i];
            }
            for(int i=0;i<n;i++){
                if(i!=n-1-i){
                    sum+=matrix[i][n-1-i];
                }
            }
            System.out.println("Diagonal Sum: "+sum);
            return;
        }
    }
    public static void main(String args[]){
        int matrix[][] = {{1,2,3},{4,5,6},{7,8,9}};
        diagonalSum(matrix);
    }
}
