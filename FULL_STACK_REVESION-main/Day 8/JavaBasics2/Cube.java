import java.util.Scanner;
class Cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int side = sc.nextInt();
        int volume = side * side * side;
        System.out.println(volume);
    }
}