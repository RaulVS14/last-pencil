package lastpencil;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final String NAME1 = "John";
        final String NAME2 = "Jack";
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many pencils would you like to use:");
        boolean isValidInput;
        String inp;
        do {
            inp = scanner.nextLine();
            isValidInput = validatedInput(inp);
        } while (!isValidInput);
        int nr = Integer.parseInt(inp);
        String[] pencils = new String[nr];
        Arrays.fill(pencils, "|");
        System.out.printf("Who will be the first (%s, %s):\n", NAME1, NAME2);
        String name = scanner.nextLine();
        while (!name.equals(NAME1) && !name.equals(NAME2)) {
            System.out.printf("Choose between '%s' and '%s'\n", NAME1, NAME2);
            name = scanner.nextLine();
        }
        System.out.println(String.join("", pencils));
        int pencilsLeft = nr;
        String currentPlayer = name;
        BotPlayer botPlayer = new BotPlayer(NAME2);
        while (pencilsLeft > 0) {
            System.out.printf("%s's turn!\n", currentPlayer);
            boolean isValidPencils;
            String pencilsToRemove;
            int remove;
            if (currentPlayer.equals(NAME1)) {

                do {
                    pencilsToRemove = scanner.nextLine();
                    try {

                        remove = Integer.parseInt(pencilsToRemove);
                    } catch (NumberFormatException e) {
                        System.out.println("Possible values: '1', '2' or '3'");
                        isValidPencils = false;
                        continue;
                    }
                    if (remove <= 0 || remove > 3) {
                        System.out.println("Possible values: '1', '2' or '3'");
                        isValidPencils = false;
                        continue;
                    }
                    if (remove > pencilsLeft) {
                        System.out.println("Too many pencils were taken");
                        isValidPencils = false;
                        continue;
                    }
                    isValidPencils = true;
                } while (!isValidPencils);
                remove = Integer.parseInt(pencilsToRemove);
            } else {
                remove = botPlayer.getPencilsToRemove(pencilsLeft);
                System.out.println(remove);
            }
            pencilsLeft -= remove;
            if (pencilsLeft < 0) {
                pencilsLeft = 0;
            }
            System.out.println(String.join("", pencils).substring(0, pencilsLeft));
            currentPlayer = currentPlayer.equals(NAME1) ? NAME2 : NAME1;
        }

        System.out.printf("%s won!\n", currentPlayer);
        scanner.close();
    }

    public static boolean validatedInput(String inp) {
        if (inp.trim().isEmpty()) {
            System.out.println("The number of pencils should be numeric");
            return false;
        }
        int nr;
        try {
            nr = Integer.parseInt(inp);
        } catch (NumberFormatException e) {
            System.out.println("The number of pencils should be numeric");
            return false;
        }
        if (nr < 0) {
            System.out.println("The number of pencils should be numeric");
            return false;
        } else if (nr == 0) {
            System.out.println("The number of pencils should be positive");
            return false;
        }
        return true;
    }
}

class BotPlayer {
    String name;

    BotPlayer(String name) {
        this.name = name;
    }

    public int getPencilsToRemove(int pencilsLeft) {
        if (pencilsLeft == 1) {
            return 1;
        }
        if (pencilsLeft % 4 == 0) {
            return 3;
        }
        if ((pencilsLeft - 3) % 4 == 0) {
            return 2;
        }
        if ((pencilsLeft - 2) % 4 == 0) {
            return 1;
        }
        Random random = new Random();
        return random.nextInt(3) + 1;
    }
}
