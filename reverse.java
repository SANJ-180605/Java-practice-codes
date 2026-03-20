package sanju_java_code_dsa;

public class reverse {
    public static void main(String[] args){
        int a=12345;
        int b=0;
        int ans=0;
        while (a > 0) {
            int rem = a % 10;
            a/=10;
            b=(b*10)+rem;
        }
        System.out.println(b);
    }
}
