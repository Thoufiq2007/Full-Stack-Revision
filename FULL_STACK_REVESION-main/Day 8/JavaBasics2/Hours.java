import java.util.Scanner;
class Hours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minutes = sc.nextInt();
        int hours = minutes / 60;
        int remaining = minutes % 60;
        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + remaining);
    }
}