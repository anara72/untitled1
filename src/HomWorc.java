//public static void main(String[] args) {
//    method(4, 7, 5, 9);
//
//}
//
//public static void method(int... numbers) {
//    for (int number : numbers) {
//        for (int i = 0; i < 10; i++) {
//            System.out.println(number + " * " + i + " = " + (number * i));
//        }
//    }
//}
//}
//
//
//method(4,7,5,9,4,5,7,4,2,5,89,865,3);
//
//}
//
//public static void method(int... numbers) {
//    int takCount = 0;
//    int jupCount = 0
//    for (int number : numbers) {
//        if (number % 2 == 0) {
//            jupCount++;
//        } else {
//            takCount++;
//        }
//    }
//
//    System.out.println("Jup san: " + jupCount);
//    System.out.println("Tak san: " + takCount);
//}
//
//method(4,7,5,9);
//
//}
//
//public static void method(int... numbers) {
//    int sum = 0;
//    int count = 0;
//    for (int number : numbers) {
//        sum += number;
//        count++;
//    }
//    System.out.println(sum / numbers.length);
//}System.out.println(getWordByIndex(3, true, "Cat", "Dog", "Bear", "Mouse"));
//
//        }
//// создали метод
//public static String getWordByIndex (int index,boolean isTrue,String ... words){
//    // проверяем есть ли в массиве индекс которую мы просим
//    if (index >= words.length){
//        return "Такого индекса в массиве нет!";
//    }
//
//    // получаем слово по индексу
//    String word = words[3];
//    // выводим на консол
//    if (isTrue){ // true or false
//        return word.toUpperCase();
//    }else {
//        return word.toLowerCase();
//    }
//}