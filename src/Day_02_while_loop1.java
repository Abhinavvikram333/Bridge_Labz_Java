import java.util.Scanner;

public class Day_02_while_loop1 {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("enter the n number :");
        int n= sc.nextInt();
        int sum=0 ;
        int i= 1;

        while (i<=n){
            sum=sum+i ;

            i++;
        }

        System.out.println(sum);


    }
}
