package string;

import java.util.Arrays;

public class AnagramString {
	public static boolean check(char ch1[], char ch2[]) {
		if(ch1.length != ch2.length) {
			return false;
		}
		int len = ch1.length;
		for( int i=0; i< len; i++) {
			if(ch1[i] != ch2[i]) {
				return false;
			}
	    }
		return true;
}
	
	public static void main ( String[] args) {
		String s1 = "listen";
		String s2 = "silent";
		char ch1[] = s1.toCharArray();
		char ch2[]  = s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		if(check(ch1,ch2)) {
			System.out.println("anagram string");
		}else {
			System.out.println("not");
		}
		
		
//		this is direct find without creating a check function 
//		if(Arrays.equals(ch1,ch2)) {
//			System.out.println("anagram string");
//		}else {
//			System.out.println("not");
//		}
	}
}