package sanju_java_code_dsa;

public class scope {
    public static void main(String[] args){
        int a=10;
        int b=20;
        System.out.println(a);
        {
                a=78;
            System.out.println(a);
                int c=99;
        }
        System.out.println(a);
//        System.out.println(c);
        for (int i = 0; i <4; i++) {
            System.out.println(i);
            int num=90;
            a=10;
        }
        System.out.println(a);
    }
    static void random(){
        int num=69;
        System.out.println(num);
    }
}
