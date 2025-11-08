import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
//        Practice 1: Create function to enter length, width and acreage
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter length: ");
        int length = scanner.nextInt();
        System.out.println("Enter width");
        int width = scanner.nextInt();
        System.out.println("Acreage = " + (length * width));
//        Practice 2: Find number / 7 except 5 from 10 to 200. Then print on the screen and separated by comma
        for (int inum = 10; inum <= 200; inum++) {
            if ((inum % 7 == 0) && (inum %  5 != 0)) {
                System.out.println("List Number is");
            }
        }

    }
}
