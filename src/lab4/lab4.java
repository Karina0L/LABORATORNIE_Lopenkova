package lab4;

import java.util.Random;
import java.util.Scanner;
public class lab4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ВВедите число n:");
        int n = scanner.nextInt();
        int[] a = new int[n];
        Random r=new Random();
        for(int i=0;i<=(n-1);i++){
           a[i]= r.nextInt(100);
           System.out.print("\n"+a[i]);
        }
        System.out.print("\n------------------------------\n");
        System.out.print("ВВедите число kol:");
        int kol = scanner.nextInt();
        int[] b = new int[n];
        Random rand=new Random();
        for(int i=0;i<=(kol-1);i++){
            b[i]= rand.nextInt(100);
            System.out.print("\n"+b[i]);
        }
        int count=0;
        for (int i=1;i<=kol-1;i++){
            if(b[i]<b[i-1]&&b[i]<b[i]+1){
                count+=1;}
        }
        System.out.print("\n Количество локальных мин.="+count);
        System.out.print("\n------------------------------\n");
        System.out.print("ВВедите число c:");
        int c = scanner.nextInt();
        int[] mas = new int[n];
        Random random=new Random();
        for(int i=0;i<=(c-1);i++){
            mas[i]= random.nextInt(100);
            System.out.print("\n"+mas[i]);
        }
        int min=mas[0];
        for(int i=0;i<=(c-1);i++){
           if (mas[i]<min){
               min=mas[i];
           }
        }
        System.out.print("\nминимальное число в массиве "+min);
    }
}
