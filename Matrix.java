import java.util.Scanner;
class Matrix{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        // 2d scanner
        System.out.print("enter the row size");
        int row = sc.nextInt();

        System.out.print("enter the col size ");
        int col = sc.nextInt();
        
        int a[][] = new int[row][col];
        int b[][] = new int[row][col];
        int c[][] = new int[row][col];
       
       //1st matrix
       for(int r=0;r<a.length;r++){
        for(int c1=0;c1<a[r].length;c1++){
            System.out.println("enter the value"+r+","+c1+"position value:");
            a[r][c1] = sc.nextInt(); 
        }
        }
        //2nd matrix
        System.out.println("matrix2");
        for(int r=0;r<b.length;r++){
        for(int c1=0;c1<b[r].length;c1++){
            System.out.println("enter the value"+r+","+c1+"position value:");
            b[r][c1] = sc.nextInt(); 
        }
        }
        //addition
        for(int r=0;r<c.length;r++){
        for(int c1=0;c1<c[r].length;c1++){
            c[r][c1] = a[r][c1]+b[r][c1];

        }}
        //printing
        for(int r=0;r<a.length;r++){
        for(int c1=0;c1<a[r].length;c1++){
            System.out.print(c[r][c1]+" ");
        }
        System.out.println();
        }
       }
    }
