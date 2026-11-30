package arrays_1D;

import java.util.Arrays;

public class Sort extends Merge {

	public static void main(String[] args) {

		int arr[] = {1,10,15,7,6,13,4};
		for ( int i=0; i<arr.length ; i++) {
			for( int j=0; j<arr.length-1-i; j++) {
				if( arr[j]> arr[j+1]) {
					int temp = arr[j+1];
					arr[j+1] = arr[j];
					arr[j] = temp;
					
				}
			}
		}
		
		System.out.print(Arrays.toString(arr));
	}

}
