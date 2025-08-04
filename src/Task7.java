import java.util.Arrays;
import java.util.Random;

public class Task7 {
    public static void main(String[] args) {
        int[] arrays = new int[1];
        for (int i = 0; i < arrays.length; i++) {
            arrays[i] = new Random().nextInt(-10, 10);
        }
        System.out.println(Arrays.toString(arrays));
        System.out.println(returnNumber(arrays));
    }

    public static boolean returnNumber(int[] arrays) {
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i] < 0) {
                return false;
            }
        }
        return true;
    }
}
