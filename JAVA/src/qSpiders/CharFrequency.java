package qSpiders;
//Finding the frequency of the characters in a String 
import java.util.*;

public class CharFrequency {
	public static void frequency(String str) {
		for(int i = 0 ; i < str.length();i++) {
			char ch = str.charAt(i);
			int count  = 1;
			for(int j=i+1 ; j< str.length();j++) {
				if(ch==str.charAt(j)) count++;
			}
			System.out.println(ch+":"+count);
			str = str.replace(ch+"","");
		}
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		frequency(str);
	}
	
	
}
