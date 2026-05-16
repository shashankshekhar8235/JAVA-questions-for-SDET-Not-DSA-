package JavaProblemsNotDSA.MostCommons;

public class CountEvenOdd{
    public static void main(String[] args) {
        int num = 4113453;
        int EvenCount = 0;
        int OddCount = 0;

        while(num!=0){
            int digit = num%10;
            if(digit%2==0){
                EvenCount++;
            }
            else{
                OddCount++;
            }
            num = num/10;
        }

        System.out.println(EvenCount);
        System.out.println(OddCount);
    }

}