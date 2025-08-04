import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        String[] name = {"Tom", "Jeri","Janna","Vudi","Krocs","Chip"};
        System.out.println("Writ name: ");
        String scan = new Scanner(System.in).nextLine();

        System.out.println(returnName(name, scan));

    }
    public static boolean returnName(String[] name,String scan){
        int a = 0;
        for (int i = 0; i < name.length; i++) {
            if (name[i].equals(scan) && i % 2 == 0){
                return true;
            }
        }
        return false;
    }
}
