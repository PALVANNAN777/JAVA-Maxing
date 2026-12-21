package qSpiders;

	import java.util.*;

	public class Solution {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();

	        StringBuilder sb = new StringBuilder();

	        String space = "";
	        StringBuilder last = new StringBuilder();

	        for(int i=1;i<=n;i++){
	            sb=new StringBuilder();
	            for(int j=0;j<n-i;j++){
	                sb.append(" ");
	            }
	            method(sb.toString(),i);
	        }

	        sb = new StringBuilder();
	        if(n==1){
	            sb.append("  #");
	        }
	        else{
	            for(int i=0;i<n;i++){
	                for(int j=0;j<=n+2;j++){
	                    if(j<n){
	                        sb.append(" ");
	                    }else{
	                        sb.append("#");
	                    }
	                }
	                sb.append("\n");
	            }
	    }

	        System.out.println(sb);


	    }

	    public static void method(String pre,int n){

	       int rows = n + 2;                       
	        int maxWidth = 2 * rows - 1;              
	        StringBuilder sb = new StringBuilder();

	        for (int r = 1; r <= rows; r++) {
	            sb.append(pre);
	            int w = 2 * r - 1;
	            sb.append(" ".repeat((maxWidth - w) / 2));
	            if (r == rows)      sb.append("*".repeat(w));                        
	            else if (r == 1)    sb.append("*");                                   
	            else                sb.append("*").append(" ".repeat(w - 2)).append("*");  
	            sb.append("\n");
	        }
	        //return sb.toString();
	        System.out.print(sb);
	    }
	}

