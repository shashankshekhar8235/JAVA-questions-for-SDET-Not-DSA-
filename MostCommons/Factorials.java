package JavaProblemsNotDSA.MostCommons;

public class Factorials {
    public static void main(String[] args) {
        int number = 5;
        int result = 1;

        for (int i =0; i <=number; i++){
            result = result * i;
        }

        System.out.println(result);
    }
}
