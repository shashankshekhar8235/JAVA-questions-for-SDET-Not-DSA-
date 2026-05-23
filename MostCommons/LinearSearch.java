package JavaProblemsNotDSA.MostCommons;

public class LinearSearch {
    public static void main(String[] args) 
        {
            int[] arr = {32,24,3,352,3,52,52,25226,7373,8};
            boolean flag = true;

            int key = 8;

            for(int i = 0; i<arr.length; i++){
                if(arr[i] == key){
                    System.out.println("Key at index: " + i);
                    flag = true;
                }
                else{
                    // System.out.println("Key not Found");
                    flag = false;
                }
            }

            if(flag == false){
                System.out.println("Key not Found");
            }
        }
    }
