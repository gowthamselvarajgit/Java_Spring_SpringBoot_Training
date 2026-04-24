public class Casting{
    public static void main(String[] args){
        byte byteNumber = 127;
        int intNumber = 12;
        byteNumber = (byte) intNumber;
        System.out.println(byteNumber);

        int x = (int) 5.6f;
        System.out.println(x);
    }
}