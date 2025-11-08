import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
//        Try Comment function
        System.out.println("Hello World");

        System.out.println("Hello " + "Testing09");
        int number1 = 10;
        int number2 = 20;

        float number3 = 3.5f;
        double number4 = 7.0f;

        String string1 = "Hello World";
        String string2 =  "Testing09";

        boolean bool1 = true;
        boolean bool2 = false;

        System.out.println(number3);

        System.out.println(string1 + " " + number1);
        System.out.println(string2 + " " + number2);

        Scanner scanner =  new Scanner(System.in);
//        System.out.println("Please enter a number: ");
//        int number6 = scanner.nextInt();
//        System.out.println("Recorded Value: " + number6);

//        System.out.println("Please enter float number: ");
//        float number7 = scanner.nextFloat();
//        System.out.println("Recorded Value: " + number7);

//        System.out.println("Please enter double number:");
//        double number8 = scanner.nextDouble();
//        System.out.println("Recorded value: " + number8);

//        System.out.println("Please enter your full name:");
//        String string3 = scanner.nextLine();
//        System.out.println("Your full name is " + string3);

        int number8 = 18;
        int number9 = 20;
        int result = number8 + number9;
        System.out.println("18 + 20 = " + result);

        int number10 = 127;
        int number11 = 35;
        int result2 = number10 - number11;
        System.out.println("127 - 35 = " + result2);

        int number12 = 12;
        int number13 = 23;
        int result3 = number12 *  number13;
        System.out.println("12 * 23 = " + result3);

        int number14 = 1274;
        int number15 = 12;
        int result4 = number14 / number15;
        System.out.println("1274 / 13 = " + result4);

        int result5 = number14 % number15;
        System.out.println("1274 % 13 = " + result5);

        int number16 = 20;
        int number17 = 10;
        boolean check1 = number16 > number17;
        boolean check2 = number16 < number17;
        boolean check3 = number16 == number17;
        boolean check4 = number16 != number17;
        System.out.println(check1);
        System.out.println(check2);
        System.out.println(check3);
        System.out.println(check4);

    }
}
