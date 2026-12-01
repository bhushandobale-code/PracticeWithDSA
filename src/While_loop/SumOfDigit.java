package While_loop;

import java.util.Scanner;

public class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number:-");
        int n =sc.nextInt();
        int sum = 0;
//        while(n!=0){
//            sum+=(n%10);
//            n/=10;
//
//        }
//        System.out.println((sum>0)?sum:-sum);

        while(n!=0){
            int rem = n%10;
            sum=sum+rem;
            n=n/10;
        }
        System.out.println((sum>0)?sum:-sum);
    }
}
