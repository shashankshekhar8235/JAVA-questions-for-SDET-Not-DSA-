package JavaProblemsNotDSA.MostCommons;

public class ReverseEachWord {

    public void ReverseWord(String s){
        String revWord = "";

        String[] strSplit = s.split(" ");

        for(int i=0; i <= strSplit.length-1; i++){

            String rev = "";

            for(int j = strSplit[i].length()-1; j>=0; j--){

                rev = rev+ strSplit[i].charAt(j);

            }

            revWord =revWord + rev + " ";

        }

        System.out.println(revWord);
    }

    public static void main(String[] args){

        ReverseEachWord rsw = new ReverseEachWord();
        rsw.ReverseWord("My Name is Shashank");

    }
    
}
