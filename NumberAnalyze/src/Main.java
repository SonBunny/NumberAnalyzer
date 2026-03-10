import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        input();
    }

    public static void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = sc.nextInt();
        System.out.println(findOddEven(number));
        System.out.println(findPositiveNegativeZero(number));
        sc.close();
    }

    public static String findOddEven(int number){
        if(number % 2 == 0){
            return "Even";
        }else{
            return "Odd";
        }

    }

    public static String findPositiveNegativeZero(int number){
        if(number > 0){
            return "Positive";
        }else if(number < 0){
            return "Negative";
        }else{
            return "Zero";
        }

    }
}