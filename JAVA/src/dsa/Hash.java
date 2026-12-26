package dsa;
//Basic Hashing
import java.util.*;
public class Hash {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array (n value) :");
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n ; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Count of numbers between the n value :");
		int[] hash = new int[n];
		for(int i = 0; i < hash.length;i++) {
		hash[arr[i]]++;
		}
		System.out.println(Arrays.toString(hash));
	}

}
