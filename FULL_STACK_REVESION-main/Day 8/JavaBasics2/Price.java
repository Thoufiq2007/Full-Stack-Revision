import java.util.Scanner;
class Price {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantity = sc.nextInt();
        double price = sc.nextDouble();
        double total = quantity * price;
        System.out.println(total);
    }
}