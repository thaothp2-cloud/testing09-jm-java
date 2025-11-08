import java.util.Scanner;

public class ConditionAndLoop {
    public static void main(String[] args) {
//        Lesson 1: Enter numbers (int) and check if it is even or odd numbers
//        Input: int number entering from keyboard =>> Using Scanner
//        Output: This number is... (even or odd)
//        Process: Using if-else to handle
//        Even Number / 2 >> number1 % 2 == 0
//        Odd Number / 2 >> number 1 % 2 != 0
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Please enter a number (int): ");
//        int number1= scanner.nextInt();
//        if (number1 % 2 == 0) {
//            System.out.println(number1 + " is even number");
//        } else {
//            System.out.println(number1 + " is odd number");
//        }
//        Lesson 2: Enter numbers (int) and check if it is positive/ negative or 0
//        Input: int number entering from keyboard >> resuse scanner above
//        Output: classify this number is positive, negative or "0"
//        Process: using if-else if-else (better performance) or if - if - if
//        if (number1 > 0) {
//            System.out.println(number1 + " is positive");
//        } else if (number1 < 0) {
//            System.out.println(number1 + " is negative");
//        } else {
//            System.out.println("This is 0 number");
//        }
//        Highlight Note: if-esle should not be used too much. In case there are so many if-else, should use switch case instead
//        Lesson 3: Find maximum number among 3 numbers
//        Input: 3 numbers (int) entered
//        Output: Determine maximun number
//        Process:
//        System.out.println("Number1: ");
//        int number1 = scanner.nextInt();
//        System.out.println("Number2: ");
//        int number2 = scanner.nextInt();
//        System.out.println("Number3: ");
//        int number3 = scanner.nextInt();
//        int maxnumber = number1;
//        if (number2 > maxnumber) {
//            maxnumber = number2;
//        }
//        if (number3 > maxnumber) {
//            maxnumber = number3;
//        }
//        System.out.println("The Max Number is: " + maxnumber);

//       Lesson 4: Taxi Bill
//        1km = 15000 vnd
//        from 2km, 1km = 12000 vnd
//        calculate taxi fee
//        System.out.println("Entering total km");
//        float totalkm = scanner.nextFloat();
//        int taxifee = 0;
//        if (0.0f <= totalkm && totalkm <= 1.0f) {
//            taxifee = taxifee + 15000;
//        } else {
//            int remainingkm = (int)Math.ceil(totalkm - 1);
//            taxifee = 15000 + remainingkm*12000;
//        }
//        System.out.println("Your Payment: " + taxifee + "VND");

//        System.out.println("Entering total km");
//        float totalkm = scanner.nextFloat();
//        int taxifee;
//        int firstkm = 15000;
//        int nextkm = 12000;
//        if (0.0f <= totalkm && totalkm <= 1.0f) {
//            taxifee = firstkm;
//        } else {
//            taxifee = firstkm + (int)Math.ceil(totalkm - 1 ) * nextkm;
//        }
//        System.out.println("Your payment:" + taxifee + " VND");

//        Loops
//        Lesson 1: Calculate the sum from 1 to 100
//        Input: enter number to calculate from 1 to 100
//        Output: Sum from 1 to 100
//        Process: Using for to handle.
//        for (<startcondition>;<endcondition>;<stopcondition>){
//        <code here>
//        }
//        <startcondition>: iterator = 1
//        <endcondition>: iterator <=n
//        <stopcondition> iterator = iterator + 1

//        int sum = 0;
//        for (int iterator = 1; iterator <= 100; iterator++) {
//            sum = sum + iterator;
//        }
//        System.out.println("Total = " + sum);

//        Lesson 2: Calculate even number from 1 to 100

//        int sum = 0;
//        for (int iterator = 2; iterator <= 1000; iterator+=2) {
//            if (iterator % 2 == 0) {
//                sum = sum + iterator;
//            }
//        }
//        System.out.println("Total Even Number = " + sum);

//        Lesson 3: Print multiplication table (x5)
//        Input: enter n value with n = n multiplication table
//        output: print n multiplication table (For ex: x5)

        Scanner scaner = new Scanner(System.in);
        System.out.println("Please enter number (<= 9): ");
        int inum = scaner.nextInt();
        if (inum <= 9) {
            for (int interator = 1; interator <= 10; interator++) {
                System.out.println(inum + " x " + interator + " = " +(inum *interator));
            }
        } else {
            System.out.println("Error Message: Number exceed allowance");
        }
     }
}
