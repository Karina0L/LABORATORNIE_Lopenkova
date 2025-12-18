package lab2;

public class lab2 {
    public static void main(String[] args) {
        int chet = 0;
        for (int katet = 1; katet <= 5; katet++) {
            for (int katet1 = 1; katet1 <= 5; katet1++) {
                chet++;
                double gipotenyza = Math.sqrt(Math.pow(katet, 2) + Math.pow(katet1, 2));
                System.out.print("\n"+ chet+ ")  " +katet+" и "+katet1+" = " + gipotenyza);
            }
        }
    }
}
