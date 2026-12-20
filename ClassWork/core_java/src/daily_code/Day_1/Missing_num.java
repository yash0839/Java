package daily_code.Day_1;

public class Missing_num {
    public static void main(String[] arge){
        int[] arr = {1,2,3,4,7,6,8,9,10};

        int n =10;
        int sum = n* (n+1)/2;
        int actualSum = 0;

        for( int i=0; i<arr.length; i++){
            actualSum+= arr[i];
        }
        int missing = sum- actualSum;
        System.out.println(missing);

    }
}
