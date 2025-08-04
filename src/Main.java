import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] arg) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("1 sandy jaz : ");
//        int number1 = scanner.nextInt();
//        System.out.println("2 sandy jaz : ");
//        int number2 = scanner.nextInt();
//        System.out.println("3 sandy jaz : ");
//        int number3 = scanner.nextInt();
//        /// method
//        System.out.println(getNumber(number1, number2, number3))
//        varargsMethod(numbers)


        String[] students = {"Abduvali", "Saikal", "Anara", "Sultan", "Bektursun", "Lukman", "Asgad"};

        System.out.println("Write student name: ");
        String searchStudent = new Scanner(System.in).nextLine();
        for ( String student : students) {
            if (student.equals(searchStudent)) {
                System.out.println("find student: " + student);
                return;
            } else {
                System.out.println("This student not found!");
            }
        }



    }
}
//                                    24, 45 ,65
//         public static  getArrays(int [] arrays);
//         for(int i=0; i<arrays.length;i+);
//         int[]number=new int[];
//


//        if (number3 >number1){
//        } else if (number3>number2){
//
//        } else if (number2 >number1 ) {
//
//        }else  if(number3 >number1) {
//        }else (  )
//    }
//
//        double ortoSan = (number1 + number2 + number3) / 3.0;
//        System.out.println(ortoSan);


//        return ortoSan;
//    }
//
//}
//


//    getArrays();
//    int[]arrays = new int[9];
//     System.out.println(Arrays.toString(arrays));
//
//     public static void   getArrays(int []arrays);
//     for(int i=0; i<arrays.length;i-);
//     arrays i--= int [i];
//    }
//
//    public int[] getArrays() {
//        return arrays;
//    }
//

// /          int number = 10;
//          getResult(int number);
//     public static String getResult(int number){
//        if(number % 2 ==0) {
//            return "Jup san";
//        }else
//            return "Tak san";
//        }
//     }
//



