package src;
import java.util.Scanner;
public class TranposeMatrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int row_size = sc.nextInt();
		int column_size = sc.nextInt();
		int[][] matrix = new int[row_size][column_size];
		for(int row_index = 0; row_index < row_size; row_index += 1) {
			for(int column_index = 0; column_index < column_size; column_index += 1) {
				matrix[row_index][column_index] = sc.nextInt();
			}
		}
		
		for(int row_index = 0; row_index < column_size; row_index += 1) {
			for(int column_index = 0; column_index < row_size; column_index += 1) {
				System.out.print(matrix[column_index][row_index] + " ");
			}
			System.out.println("");
		}
	}
}
