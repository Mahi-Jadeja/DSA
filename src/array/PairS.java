package array;

public class pair {
    public static void printPairs(int arr[]){
        int count = 0 ;
        for(int i=0;i < arr.length;i++){
            int current = arr[i];
            for(int j = i+1 ; j < arr.length ; j++){
                System.out.print("( "+current + ", " + arr[j] + " )");
                count++;
            }
            System.out.println();

        }
        System.out.println("the count is : " + count);
    }

    public static void main(String[] args) {
        int marks[] = {2,3,4,5,6,7,8,9};
        printPairs(marks);
    }
}
