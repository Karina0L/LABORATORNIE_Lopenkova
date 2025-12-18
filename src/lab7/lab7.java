package lab7;

import lab7.lclassa.NumbersSeries;
import lab7.lclassa.PositiveNumbersSeries;

public class lab7 {
    public static void main(String[] args)
    {
        NumbersSeries numbersSeries=new NumbersSeries();
        System.out.println(numbersSeries.sum(5));
        System.out.println(numbersSeries.sum(5,6));
        System.out.println(numbersSeries.sum(new int[] {1,2,3,4,5}));
        PositiveNumbersSeries positiveNumbersSeries=new PositiveNumbersSeries();
        System.out.println(positiveNumbersSeries.sum(new int [] {1,-2,3,-4,-5,6}));
    }
}
