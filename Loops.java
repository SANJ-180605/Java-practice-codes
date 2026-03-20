package sanju_java_code_dsa;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("enter the salary of the person\n");
        int salary=in.nextInt();
        if (salary>10000)
        {
            System.out.println("the person is fit of bonos\n");
        }
        else
        {
            System.out.println("the person not eligible gor the bonus");
        }

        for (int n=1; n <= 5 ; n += 1){
            System.out.println(n);
    }
    }
}
