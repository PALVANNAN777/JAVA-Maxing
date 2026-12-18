package qSpiders;

public class VowelConsonantCount {
	public static void CountVowConst(String str) {
		int v = 0;
		int c = 0;
		for(int i = 0 ; i < str.length();i++) {
			char ch = str.charAt(i);
			if(ch == 'a'||ch == 'A'||ch == 'e'||ch == 'E'||ch == 'i'||ch == 'I'||ch == 'o'||ch == 'O'||ch == 'u'||ch == 'U') {
				v++;
			}
			else if(ch >= 65 && ch <= 122) {
				c++;
			}
		}
		System.out.println("Vowel "+v+" Consonants "+c);
	}
	public static void main(String[] args) {
		String str = "hElLo W$rlD28";
		CountVowConst(str);
	}

}
