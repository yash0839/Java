package array_2D;

public class AccessingEle {
     public static void main (String []arge) {
    	 int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
    	 
    	 for(int i=0; i< arr.length; i++) {
    		 for( int j =0; j<arr.length; j++) {
    			 System.out.print(arr[i][j]);
    		 }
    		 System.out.println( );
    	 }
     }
}
