package Day 8.W1Set3QP;

import java.util.Scanner;
class NaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;

        do {
            System.out.println(i);
            i++;
        } while (i <= n);
    }
}