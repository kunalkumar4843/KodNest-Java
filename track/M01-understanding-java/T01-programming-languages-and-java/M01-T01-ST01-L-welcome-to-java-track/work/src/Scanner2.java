import java.util.Scanner;

public class Scanner2 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter byte value : ");
        byte a = scan.nextByte();
        System.out.println("Byte value is : " + a);

        System.out.println("Enter short value : ");
        short b = scan.nextShort();
        System.out.println("Short value is : " + b);

        System.out.println("Enter int value : ");
        int c = scan.nextInt();
        System.out.println("Integer value is : " + c);
    }
}
