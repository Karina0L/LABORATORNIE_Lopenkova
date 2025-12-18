package lab1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int toplivo_lit = 8;
        int km=250;
        int litrnakm= toplivo_lit * km;
        double litrov_na_gorojy= litrnakm/100;
        double chena=litrov_na_gorojy*52.50;
        System.out.print(chena);
        System.out.print("\n----------------------------\n");
        int pochovi_index=12345678;
        System.out.print(pochovi_index);
        System.out.print("\n----------------------------\n");
        boolean true_or_false=(true && false) || (true && !false);
        boolean f=true && false;
        boolean t=true && !false;
        boolean tf=f||t;
        System.out.print(true_or_false+ "\n");
        System.out.print(t+ "||"+ f+ "=" +tf);
    }
}

