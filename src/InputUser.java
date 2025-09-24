import java.util.Scanner;

public class InputUser {
    private Scanner scanner;

    public InputUser() {
        scanner = new Scanner(System.in);
    }


    public int getNumber(String msg, int min, int max) {
        int inputInt;
        while (true) {
            System.out.print(msg + " (" + min + "-" + max + "): ");
            String inputStr = scanner.nextLine();

            try {
                inputInt = Integer.parseInt(inputStr.trim());
                if (inputInt >= min && inputInt <= max) {
                    return inputInt;
                } else {
                    System.out.println("Error: please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: you must enter an integer.");
            }
        }
    }

    public void closeScanner(){

        scanner.close();
    }
}