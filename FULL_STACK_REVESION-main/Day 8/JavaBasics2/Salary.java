import java.util.Scanner;
class Salary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double basic = sc.nextDouble();
        double hra = sc.nextDouble();
        double da = sc.nextDouble();
        double gross = basic + hra + da;
        System.out.println(gross);
    }
}