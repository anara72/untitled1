public class HomeWork {
    public static void main(String[] args) {
        new Phone();

        Phone phone =new Phone();
        phone.brand ="Apple";
        phone.model ="16 pro Max";
        phone.memory=256;
        phone.capacity =100;
        phone. processor ="SnapDragon";
        phone.price  = 1000000;
        phone .colour = "Blue";
        Phone phone2 = new Phone();
        phone2.brand ="MI";
        phone2.model ="Not 9";
        phone2.memory= 64;
        phone2.capacity=100;
        phone2.processor="SnapDragon";
        phone2.price=20000;
        phone2.colour = "Black";
        System.out.println(
                "Brand:" + phone.brand +"\n"+
                 "Model:" + phone.model +"\n" +
                 "Memory:"+phone.memory +"\n"+
                 "Capacity:"+ phone.capacity +"\n"+
                 "Processor:" + phone.processor +"\n"+
                 "Price:"+ phone.price+"\n" +
                 "Color:" + phone.colour);
        System.out.println(
                "Brand:" + phone2.brand +"\n"+
                "Model:" + phone2.model +"\n" +
                "Memory:"+phone2.memory +"\n"+
                "Capacity:"+ phone2.capacity +"\n"+
                "Processor:" + phone2.processor +"\n"+
                "Price:"+ phone2.price+"\n" +
                "Color:" + phone2.colour);
    }}















//        System.out.println(getNumber(78, 12, 34, 56, 78, 99, 45));
//
//    }
//
//    public static boolean getNumber(int number, int... varargs) {
//        for (int i = 0; i < varargs.length; i++) {
//            if (varargs[i] == number) {
//                return true;
//            }
//        }
//        return false;
//    }
//}
