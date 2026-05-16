package JavaProblemsNotDSA.MostCommons;

public class PrimeNumber{
    public static void main(String[] args) {
        int num = 25;
        boolean isPrime = true;

        for(int i = 2; i<=num/2; i++){
            if(num%i==0){
                isPrime = false;
                break;
            }
        }

        if (isPrime == true){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
    }
}