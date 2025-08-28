public class Main{
    public static void main(String[] args){
        int i,n=7,j,k=1;
        int[][] arr=new int[n][n];
        for (i=0;i<n;i++){
            for(j=0;j<=i;j++){
                if (i<2||j==0||j==i){
                    arr[i][j]=1;
                }else{
                    arr[i][j]=arr[i-1][j-1]+arr[i-1][j];
                }
            }
        }for(i=0;i<n;i++){
            for(j=0;j<n-i-1;j++){
                System.out.print(" ");
            }for(j=0;j<=i;j++){
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }
    }
}
/*
==OUTPUT==
      1 
     1 1 
    1 2 1 
   1 3 3 1 
  1 4 6 4 1 
 1 5 10 10 5 1 
1 6 15 20 15 6 1 

=== Code Execution Successful ===
*/