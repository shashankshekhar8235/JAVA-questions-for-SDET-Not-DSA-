package JavaProblemsNotDSA.MostCommons;

public class ReverseString {

    // APPROACH 1

    public void ReverseStr(String s){

        String rev = "";

        for(int x=s.length()-1; x >= 0; x--){

            rev = rev + s.charAt(x);

        }

        System.out.println(rev);

    }

    //APPROACH 2
    // public void ReverseStr(String s){

    //     char[] st = s.toCharArray();
    //     String rev = "";

    //     for(int i=st.length-1; i>=0; i--){

    //         rev = rev+st[i];

    //     }

    //         System.out.println(rev);

    // }


    public static void main(String[] args){

        ReverseString rs = new ReverseString();
        rs.ReverseStr("Shashank");

    }
    
}
