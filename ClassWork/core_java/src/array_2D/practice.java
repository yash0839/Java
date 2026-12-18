package array_2D;
class practice {
    public static void main(String[] args) {
        
        // Sum of Array Elements
        int arr[] = {1, 2, 3, 4, 5};
		int sum = 0;
		for(int i =0; i<arr.length; i++){
			sum += arr[i];
		}
		System.out.println(sum);
        

        //count event no. in array
        	int countofEven =0;

		for( int i=0; i< arr.length ; i++){
			if(arr[i] % 2 == 0){
				countofEven++;
			}
		}
		System.out.println(countofEven);


       // Find largest Integer in Array
		int largest = arr[0];
		for( int i =0; i< arr.length; i++){
			if(arr[i] >largest){
				largest = arr[i];
			}
		}
		System.out.print(largest);


        // Search for a Word

		// boolean found = false;

		// for( int i=0; i< arr.length; i++){
		// 	if( arr[i].equals(search)){
		// 		found = true;
		// 		break;
		// 	}
		// }
		// if( found){
		// 	System.out.print("Found");
		// }else{
		// 	System.out.print("Not Found");
		// }



        // Replace all values at even indices with 0 and print the modified array

		for( int i=0; i< arr.length; i++){
			if(i % 2 ==0){
				arr[i]=0;
			}
		}
		System.out.print('[');
		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i]);

			if(i< arr.length -1){
				System.out.print(", ");
			}
		}
		System.out.print("]");


        // Count Positive and Negative Numbers

		int pos = 0;
		int neg= 0;
		for( int i =0; i<arr.length; i++){
			if( arr[i]> 0){
				pos++;
			}else if(arr[i]<0){
				neg++;
			}
		}
		System.out.println("Positive: " + pos);
		System.out.println("Negative: " + neg);




        // Find Duplicate Elements in an Array

        int [] duplicate = new int[arr.length];
        int count = 0;

        for(int i = 0; i < arr.length; i++){
        boolean found = false;

        for (int j = 0; j < i; j++){
            if (arr[i]==arr[j]){
			found = true;
			break;
		}
	}
	if(found) {
		boolean alreadyPrinted = false;

		for(int k = 0; k < count; k++){
			if(duplicate[k] == arr[i]) {
				alreadyPrinted = true;
				break;
			}
		}
		if(!alreadyPrinted){
			System.out.print(arr[i]+ " ");
			duplicate[count] = arr[i];
			count++;
		}
	}
}
		// Type your code below
		
	}
}

