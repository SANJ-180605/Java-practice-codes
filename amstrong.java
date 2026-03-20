package sanju_java_code_dsa;

import java.util.Scanner;

public class amstrong {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("enter the value \n");
        int n=in.nextInt();
        int m=getamstrong(n);
        if(n==m)
        {
            System.out.println("yes it is a amstrong number");
        }
        else
        {
            System.out.println("it is not the amstrong number");
        }
    }
    static int getamstrong(int a)
    {
        int sum=0;
        while (a>0)
        {
            int rem=a%10;
            a=a/10;
            rem=rem*rem*rem;
            sum=sum+rem;
        }
        System.out.println(sum);
        return sum;
    }
}
