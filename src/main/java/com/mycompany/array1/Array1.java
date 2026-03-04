
package com.mycompany.array1;

import java.util.Scanner;

public class Array1 {
    public static int [][][]addArray(int[][][]a,int[][][]b){
        int x=a.length;
        int y=a[0].length;
        int z=a[0][0].length;
        int[][][]result =new int[x][y][z];
        for(int i=0;i<x;i++){
        for(int j=0;j<y;j++){
        for(int k=0;k<z;k++){
            result[i][j][k]= a[i][j][k]+b[i][j][k];
        }    
        }    
        }  return result;
    }
 public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     System.out.println("Enter Dimensions x :");
          
     int x=in.nextInt();
     System.out.println("Enter Dimensions y :");
     int y= in.nextInt();
      System.out.println("Enter Dimensions z :");
     int z=in.nextInt();
     int A[][][]=new int [x][y][z];
     int B[][][]=new int [x][y][z];
     System.out.println("Enter ELement of A: ");
       for(int i=0;i<x;i++){
        for(int j=0;j<y;j++){
        for(int k=0;k<z;k++){
             A[i][j][k] = in.nextInt();

        }
    }
}
       System.out.println("Enter Element of B: ");
        for(int i=0;i<x;i++){
        for(int j=0;j<y;j++){
        for(int k=0;k<z;k++){
            B[i][j][k] =in.nextInt();  
        }
        }
         }
        int[][][]result = addArray (A,B);
         System.out.println("Result: ");   
             for(int i=0;i<x;i++){
        for(int j=0;j<y;j++){
        for(int k=0;k<z;k++){
            System.out.print(result[i][j][k]+" ");   
        }
            System.out.println();
        }
                 System.out.println();
        }
             System.out.println();
        }  
        }
       
 