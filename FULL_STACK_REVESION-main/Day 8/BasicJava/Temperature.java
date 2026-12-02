package Day 8.BasicJava;

import java.util.Scanner;
class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c = sc.nextDouble();
        double f = (c * 9 / 5) + 32;
        System.out.println(f);
    }
}