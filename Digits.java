package Day8Task;

import java.util.Scanner;

public class Digits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int a = Math.abs(sc.nextInt());

        int sum = 0;

        while(a > 0){
            int digits = sum % 10;
            sum = sum + digits;
            sum = sum / 10;
        }

        System.out.println("Sum of digits:" + sum);

    }
}
