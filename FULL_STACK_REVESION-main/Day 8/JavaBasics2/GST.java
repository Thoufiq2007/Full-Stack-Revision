import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        double gst = sc.nextDouble();
        double total = price + (price * gst / 100);
        System.out.println(total);
    }
}