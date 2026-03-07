package JavaProblemsNotDSA.MostCommons;

public class PalindromeString {
    
    public void PalindromeStr(String s){

        String rev = "";

        for(int i=s.length()-1;i>=0; i--){

            rev = rev + s.charAt(i);

        }

        if(s.equals(rev)){

            System.out.print("PALINDROME");

        }
        else{

            System.out.print("NOT PALINDROME");

        }

    }

    public static void main(String[]args){

        PalindromeString pal = new PalindromeString();
        pal.PalindromeStr("000");

    }

}
