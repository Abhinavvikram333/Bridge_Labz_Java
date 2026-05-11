import java.util.Scanner;

public class Day_02_for_loop2 {
    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("enter the sum of  n number :");

        int n = sc.nextInt();
        String str = Integer.toString(n);
        String reversed = "" ;

        for (int i = str.length()-1;i>=0;i--){
            reversed = reversed + str.charAt(i);

        }

        int result = Integer.parseInt(reversed);

        System.out.println("Reverse = " + result);


        System.out.println("str" + str );
        System.out.println("rev" + reversed );

        if (str.equals(reversed)){
            System.out.println("it is palindrome ");
        }
        else{
            System.out.println("it is not  palindrome ");
        }



    }
}

