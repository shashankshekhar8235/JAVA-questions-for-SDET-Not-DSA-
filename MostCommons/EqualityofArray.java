package JavaProblemsNotDSA.MostCommons;

public class EqualityofArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int[] arr2 = {1,2,4,5,6,9};

        if(arr.length == arr2.length){

            // boolean isEquals = true;

            for(int i=0; i<arr.length; i++){

                if(arr[i] != arr2[i]){
                    System.out.println("Not equal at index: " + i);
                    // isEquals = false;
                    break;
                }

            }
        }
        else{
            System.out.println("ARRAY SIZE NOT EQUAL");
        }
    }
}
