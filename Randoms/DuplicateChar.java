package JavaProblemsNotDSA.Randoms;

// Take an input of any random String and find all the duplicate characters in the string, eliminate them and give me the corrected String

public class DuplicateChar {

    public void DupCheckOfChar(String s){

        String[] str2 = s.split(" ");
        String finalWord = "";

        for(int i=0; i<str2.length; i++){

            String CurrentWord = str2[i];
            String UniqueWord = "";

            for(int j=0; j < CurrentWord.length(); j++){

                char c = CurrentWord.charAt(j);

                if(UniqueWord.indexOf(c) == -1){
                    UniqueWord = UniqueWord + c;
                }

            }

            finalWord = finalWord + UniqueWord + " ";

        }

        System.out.println(finalWord);

    }

    public static void main(String[] args){

        DuplicateChar dp = new DuplicateChar();
        dp.DupCheckOfChar("eeeeffffasdas");

    }
    
}
