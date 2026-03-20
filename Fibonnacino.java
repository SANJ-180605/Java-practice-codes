package sanju_java_code_dsa;

import java.util.Scanner;

public class Fibonnacino {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int a=0;
        int b=1;
        int count=2;
        while (count<=n)
        {
            int temp = a;
            a = a + b;
            b = temp;
            count++;
        }
        System.out.println(b);

    }
}
