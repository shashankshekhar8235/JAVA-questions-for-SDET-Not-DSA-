package JavaProblemsNotDSA.MostCommons;

public class CountDigits {
    public static void main(String[] args) {
        int num = 42134;
        int digits = 0;

        while(num!=0){
            digits++;

            num = num/10;
        }

        System.out.println(digits);
    }
}
