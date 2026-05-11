import java.util.Scanner;


public class Day_02_for_loop1 {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("enter the sum of  n number :");
        int n= sc.nextInt();
        int sum=0 ;



        for (int i ; n>0 ;n-- ){
            //System.out.println(n);
            sum = sum + n ;




        }

        System.out.println(sum);

    }
}
