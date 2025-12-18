package lab3;

import java.util.Scanner;

public class lab3   {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("ВВедите число х\n");
        int x=scanner.nextInt();
        if(x>0){
            System.out.print("+");
        }
        else if (x<0) {
            System.out.print("-");
        }
        else  System.out.print("0");
        System.out.print("\n------------------------------");
        System.out.print("\nВВедите число n\n");
        int n=scanner.nextInt();
        switch (n%3){
            case 0:System.out.print("Fizz"); break;
            case 1:break;
            case 2:break;
        }
        switch (n%5){
            case 0:System.out.print("Buzz");break;
            case 1:break;
            case 2:break;
            case 3:break;
            case 4:break;}
        System.out.print("\n------------------------------");
        System.out.print("\nВВедите число a\n");
        int a=scanner.nextInt();
        System.out.print("\nВВедите число b\n");
        int b=scanner.nextInt();
        System.out.print("\nВВедите число c\n");
        int c=scanner.nextInt();
        int ab=(a>b)?a:b;
        int abc=(ab>c)?ab:c;
        System.out.print("\nНаибольшее число" + abc);
        System.out.print("\nНаибольшее число" + ((a>b)?((a>c)?a:c):((b>c)?b:c)));
        System.out.println("\nНаибольшее число" + ((a<=b ) ? ((b > c) ? b : c) : a));
        }
    }

