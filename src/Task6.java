import java.util.Arrays;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        String[] name = {"Tom", "Urmat", "Aizat", "Artur"};
        System.out.println("Writ name: ");
        String scan = new Scanner(System.in).nextLine();


        System.out.println(getWord(name, scan));

    }

    public static boolean getWord(String[] name, String scan) {

        for (int i = 0; i < name.length; i++) {
            if (name[i].equals(scan)) {
                return true;
            }
        }

        return false;
    }
}
