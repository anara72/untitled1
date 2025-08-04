import java.util.Random;

public class Tasc9 {
    public static void main(String[] args) {
        int[] array = {12, 20, 30, 45, 50, 200};
        int[] result = massiv(array);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static int[] massiv(int[] array) {
        Random random =new Random();
        int[] array2 = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            array2[i] = random.nextInt(1,100);
        }
        return array2;
    }
}
