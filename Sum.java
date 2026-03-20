package sanju_java_code_dsa;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args){
        System.out.println("enter the two numbers to be added\n");
        Scanner input=new Scanner(System.in);
        int num1 =input.nextInt();
        int num2 =input.nextInt();
        int sum = num1+num2;
//        float num1 =input.nextFloat();
//        float num2 =input.nextFloat();
//        float sum = num1+num2;
        System.out.println("sum of the numbers is : "+sum);
    }
}
