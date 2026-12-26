package qSpiders;

public class MaxFreq {
	
	public static void MaximumFreq(String str) {
		boolean[] vis = new boolean[str.length()];
		int max = 0;
		char maxchar = '\u0000'; //The unicode null value , whose numerical value is 0.
		for(int i = 0; i< str.length(); i++) {
			int count = 1;
			char ch = str.charAt(i);
			for(int j = i+1; j<str.length();j++) {
				char ch2 = str.charAt(j);
				if(ch == ch2) {
					count++;
					vis[j]= true;
				}
				else break;
			}
			if(count > max) {
				max = count;
				maxchar = ch;
			}
		}
		System.out.println("Max frequency "+maxchar);
	}
	public static void main(String[] args) {
		String str = "abbbaacddefaa";
		MaximumFreq(str);
	}

}
