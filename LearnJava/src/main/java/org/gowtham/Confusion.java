package org.gowtham;

//class A{
//    void show(){
//        System.out.println("H");
//    }
//}
//class B extends A{
//
//}
//class C extends B{
//
//}
//class D extends C{
//
//    void show(){
//        super.show();
//        System.out.println("Hai");
//    }
//
//}
public class Confusion {
    public static void main(String[] args) {
        String input = "Hello world"; // Split the string into words
         String[] words = input.split(" ");
        System.out.print(words[0] + " "); // Reverse the order of words
//         for (int i = words.length - 1; i >= 0; i--) {
//             System.out.print(words[i] + " ");
//         }
    }
}
