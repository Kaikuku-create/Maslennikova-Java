import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print(" Введите а ");
        int a = s.nextInt();
        System.out.print(" Введите b ");
        int b = s.nextInt();

        System.out.println(a>b ? "a > b" : a < b ? "a<b" : "a=b");

        System.out.println(" a + b = " + (a+b));
        if (a>b){
            System.out.println(" a - b = " + (a-b));
            if (b != 0){
                System.out.println(" a : b = " + (double)(a/b));}
            else{ System.out.println(" деление на ноль не возможно ");}}
        else {System.out.println(" b - a = " + (b-a));
            if (a != 0){
                System.out.println(" b : a = " + (double)(b/a));}
            else{ System.out.println(" деление на ноль не возможно ");}}
        System.out.println(" a * b = " + (a*b));}
}