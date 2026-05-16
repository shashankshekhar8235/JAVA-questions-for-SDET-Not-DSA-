package JavaProblemsNotDSA.MostCommons;

public class SumOfDigits {

    public static void main(String[] args) {
        int num = 141;
        int sum = 0;

        while(num!=0){
            int digit = num%10;
            sum = sum + digit;

            num = num/10;
        }

        System.out.println(sum);
    }
    
}
