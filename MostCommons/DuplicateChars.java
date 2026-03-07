package JavaProblemsNotDSA.MostCommons;

public class DuplicateChars {

    // APPROACH 1
    public void DupChar(String s){

        char key = 'a';

        for(int i= 0; i <s.length(); i++){

            if(s.charAt(i) == key){

                System.out.println("Found at index: " + i);

            }

        }

        

    }
    
    public static void main(String[]args){

        DuplicateChars dupc = new DuplicateChars();
        dupc.DupChar("Shashank");

    }
}
