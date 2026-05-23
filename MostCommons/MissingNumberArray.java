package JavaProblemsNotDSA.MostCommons;

public class MissingNumberArray {

    public static void main(String[] args) {
        int[] arr = {1,2,3,5,6};
        // int missing = 0;
        int CurrentTotal = 0;
        int n = arr.length + 1;

        int ExpectedtotalArr = n * (n+1)/2;

        for(int i=0; i<arr.length; i++){

            CurrentTotal = CurrentTotal +arr[i];

        }

        int missing = ExpectedtotalArr - CurrentTotal;

        System.out.println("Missing value: " + missing);

    }

}
