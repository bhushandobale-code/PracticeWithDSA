package loops;

import java.util.Scanner;

public class EvenNo {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Number:-");
        int n = sc.nextInt();
//        for(int i=1;i<=n;i++)
//        {
//            if( i%2 == 0) {
//                System.out.print(i+" ");
//
//            }
//        }

        //logic2
//        for( int i=2;i<=n;i=i+2){
//
//            System.out.print(i+" ");
//        }

        //logic 3
        for(int i=2;i<=n;i++){
            if(i%2 == 0){
                System.out.print(i+" ");
                i++;
            }
        }
    }
}
