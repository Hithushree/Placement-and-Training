public class tribonacci {

    public static void main(String args[]){
        int a=0,n=0;
        int b=1,c=1, sum=0;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        while(n<10){
            sum=a+b+c;
            a=b;
            b=c;
            c=sum;
            System.out.println(sum);
            n++;

        }
    }
}

