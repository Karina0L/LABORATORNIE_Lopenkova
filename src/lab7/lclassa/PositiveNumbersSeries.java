package lab7.lclassa;

public class PositiveNumbersSeries extends NumbersSeries {
    @Override
    public int sum(int[] arr) {
        int result = 0;
        for (int num : arr) {
            if (num > 0) {
                result += num;
            }
        }
        return result;
    }
}
