package JavaProblemsNotDSA.MostCommons;

public class ArrayDuplicates {
    public static void main(String[] args) {
        int[] arr = {1,2,3,45,1,5};
        // int CurrentEle = arr[0];

        for(int i =0; i<arr.length; i++){

            int CurrentEle = arr[i];

            for(int j = i+1; j<arr.length; j++){
                if(CurrentEle == arr[j]){
                   System.out.println("Duplicate of index: " + i + " at index: " + j);  
                }
            }

        }

    }
}
