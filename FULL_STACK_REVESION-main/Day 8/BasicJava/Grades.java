package Day 8.BasicJava;

import java.util.Scanner;
class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        if (marks >= 90 && marks <= 100)
            System.out.println("A");
        else if (marks >= 75)
            System.out.println("B");
        else if (marks >= 60)
            System.out.println("C");
        else if (marks >= 35)
            System.out.println("D");
        else
            System.out.println("Fail");
    }
}