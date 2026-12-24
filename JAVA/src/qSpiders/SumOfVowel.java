package qSpiders;

public class SumOfVowel {
	public static int sumOfVowelIndex(String str) {
		int sum = 0;
		for(int i = 0; i < str.length() ; i++) {
			char ch = str.charAt(i);
			if(ch == 'a'||ch == 'A'||ch == 'e'||ch == 'E'||ch == 'i'||ch == 'I'||ch == 'o'||ch == 'O'||ch == 'u'||ch == 'U') {
				sum += i;
			}
		}
		return sum;
	}
	
	public static void main(String[] args) {
		String str = "hellO ApplE";
		System.out.println("The Sum of all indexes of vowel characters is "+sumOfVowelIndex(str));
	}

}
