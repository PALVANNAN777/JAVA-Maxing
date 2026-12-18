package qSpiders;

public class CaseCount {
	
	public static void CountCases(String str) {
	int upperCase = 0;
	int lowerCase = 0;
	for(int i = 0; i < str.length();i++) {
	if(str.charAt(i) >= 65 && str.charAt(i) <= 90) {
		upperCase++;
	}
	else if(str.charAt(i) >= 97 && str.charAt(i) <= 122) {
		lowerCase++;
	}
	}
	System.out.println("UpperCase Count :"+ upperCase +"LowerCase Count :"+ lowerCase);
	}
	
	public static void main(String[] args) {
		String str = "hElLo W$rlO28";
		CountCases(str);
	}
}
