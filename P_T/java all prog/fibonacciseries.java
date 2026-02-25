import java.util.Scanner;

public class fibonacciseries {
    public static void main(String args[]){
        int a=0,n=0;
        int b=1, sum=0;
        System.out.println(a);
        System.out.println(b);
        while(n<10){
            sum=a+b;
            a=b;
            b=sum;
            System.out.println(sum);
            n++;

        }
    }
}
