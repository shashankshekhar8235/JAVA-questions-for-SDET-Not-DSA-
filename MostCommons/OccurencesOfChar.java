package JavaProblemsNotDSA.MostCommons;

public class OccurencesOfChar {
    
    public int occOfChar(String s){

        char search = 'a';
        int count = 0;

        for(int x= s.length()-1; x>= 0; x--){

            if (s.charAt(x) == search){
                count++;
            }

        }

        return count;

    }

    public static void main(String[]args){

        OccurencesOfChar och = new OccurencesOfChar();
        System.out.println(och.occOfChar("Shashank"));

    }
}
