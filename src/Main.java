//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static InputUser input = new InputUser();

    public static void main(String[] args) {
        int num = input.getNumber("Enter a number ",1,1000);
        if (isPrime(num)){
            System.out.println(num+ " is a prime number");
        }
        else {
            System.out.println(num+ " is not a prime number");
        }
        input.closeScanner();

        System.out.println("-----------------------------------------------");
        printPrimeNumbers(100);

    }
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void printPrimeNumbers(int n) {

        System.out.print("Prime numbers between 1 and 100 are: ");
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

}