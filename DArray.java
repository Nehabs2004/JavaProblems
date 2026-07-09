import java.util.*;
public class DArray {
    public static void main(String args[]){
        int arr[][] =new int[2][3];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.println("Enter a number");
                arr[i][j] = sc.nextInt();
            }
        }
        for(int k=0;k<2;k++){
            for(int l=0;l<3;l++){
                System.out.print(arr[k][l]+" ");
            }
            System.out.println();
        }
    }
    
}
