import java.util.*;
public class ArrayListDemo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        for(int index = 0; index < 5; index += 1){
            numbers.add(sc.nextInt());
        }

        System.out.println("Numbers: " + numbers);
        
    }
}