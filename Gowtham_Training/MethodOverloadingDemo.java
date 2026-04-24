import java.util.Scanner;

class Calculator{

    public int adderFunction(int number1, int number2){
        return number1 + number2;
    }
    public int adderFunction(int number1, int number2, int number3){
        return number1 + number2 + number3;
    }
    public double adderFunction(double number4 , double number5){
        return number4 + number5;
    }
}

public class MethodOverloadingDemo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();

        double number4 = sc.nextDouble();
        double number5 = sc.nextDouble();

        Calculator object = new Calculator();
        System.out.println("Number 1 + Number 2 : " + object.adderFunction(number1, number2));
        System.out.println("Number 1 + Number 2 + Number 3: " + object.adderFunction(number1, number2, number3));
        System.out.println("Number 4 + Number 5 (Double) : " + object.adderFunction(number4, number5));

    }
}