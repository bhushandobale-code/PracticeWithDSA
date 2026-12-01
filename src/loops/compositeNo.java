package loops;

import java.util.Scanner;

public class compositeNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number:");
        int n =sc.nextInt();
        boolean flag= true;
//        for(int i=2;i<=n-1;i++){
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%2==0) {
                flag = false;
                  break;

            }
        }
            if(n==1) System.out.print("Neither prime Nor composite");
            else if(flag==false) System.out.print("Composite Number");
            else System.out.print("Prime No");

        }
    }

