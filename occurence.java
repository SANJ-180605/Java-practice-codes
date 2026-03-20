package sanju_java_code_dsa;

import java.util.Scanner;

public class occurence {
    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.println("enter the elements\n");
        int a = 12345;
////        for(int i=0;i<7;i++)
////        {
////            a= in.next();
////        }
//        System.out.println("enter the number to be found of occerence\n");
//        int num= in.nextInt();
//        int count=0;
//        for (int i = 0; i < 7; i++) {
//            if(a[0]==num)
//            {
//                count++;
//            }
//            System.out.println(count);
        int count = 0;
        while (a > 0) {
            int rem = a % 10;
            if (rem == 5) {
                a=count ;
            }
            a = a / 10;
        }
        System.out.println(count);
    }
}