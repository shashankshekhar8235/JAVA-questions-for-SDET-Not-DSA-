package JavaProblemsNotDSA.MostCommons;

public class ReverseNumber{
    public static void main(String[] args) {
        int num =  13341;
        int revnum = 0;

        while(num!=0){
            int digit = num%10;
            revnum = revnum*10 + digit;

            num = num/10;
        }

        System.out.println(revnum);
    }
}