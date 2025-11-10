package array;

public class preSub {//brute force
    public static void subArr(int arr[]){
        int count = 0 ;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0;i < arr.length;i++){

            for(int j = i ; j < arr.length ; j++){

                int currenrSumOfsubArr = 0 ;

                //i = start and j = end we print all the element from start to end
                for(int k = i ; k <= j ; k ++){
                    System.out.print(arr[k] + "  ");//print the subb array
                    currenrSumOfsubArr = currenrSumOfsubArr + arr[k];

                }
                //find maxsum
                if(maxSum < currenrSumOfsubArr){
                    maxSum = currenrSumOfsubArr;
                }
                count++;
                System.out.println();
                System.out.println("the sum of the subarray " + currenrSumOfsubArr);
                System.out.println();
            }
            System.out.println();

        }
        System.out.println("the count is : " + count);
        System.out.println("tne maximum sum of subarray " + maxSum);
    }

    public static void main(String[] args) {
        int marks[] = {2,3,4,5,6,7,8,9};
        subArr(marks);
    }
}
