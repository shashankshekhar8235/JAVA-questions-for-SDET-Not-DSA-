package JavaProblemsNotDSA.MostCommons;

public class MinMaxArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};

        int CurrentMax = arr[0];
        int CurrentMin = arr[0];

        for (int i =0; i <arr.length-1; i++){
            if(arr[i] < arr[i+1]){
                CurrentMax = arr[i+1];
            }
        }

        System.out.println(CurrentMax);

        for (int i =0; i <arr.length-1; i++){
            if(arr[i] > arr[i+1]){
                CurrentMin = arr[i+1];
            }
        }

        System.out.print(CurrentMin);
    }
}
