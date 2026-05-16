package JavaProblemsNotDSA.MostCommons;

public class MissingNumberArray {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int n = arr.length + 1;
        int sum = 0;

        int total = n * (n+1)/2;

        for(int i=0; i<n-1; i++){
            sum = sum + arr[i];
        }

    int missingNumber = total - sum;;
    System.out.println("Missing number is: " + missingNumber);

    }
}
