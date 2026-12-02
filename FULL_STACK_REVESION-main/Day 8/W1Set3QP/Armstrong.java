package Day 8.W1Set3QP;

import java.util.Scanner;
class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n, sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit * digit;
            n /= 10;
        }

        if (temp == sum)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }
}