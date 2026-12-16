package string;

public class RepeatedChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "hello";
		char ch[] = str.toCharArray();
		for(int i =0; i<ch.length; i++) {
			int ct =0;
			if(ch[i] != '\u0000') {
				for( int j=0; j<ch.length; j++) {
					if(ch[i] == ch[j]) {
						ct++;
						
						 if (j != i) {
	                            ch[j] = '\u0000';
	                        }
					}
				}
				if(ct > 1) {
					System.out.print(ch[i]);
				}
			}
		}

	}

}
