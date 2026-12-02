package Day 8.BasicJava;

import java.util.Scanner;
class Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double length = sc.nextDouble();
        double width = sc.nextDouble();
        System.out.println(length * width);
    }
}