package render;

public class ConsoleMenuRenderer implements MenuRenderer {

    @Override
    public void printMainMenu() {
        String START_OPTION = "1";
        String PAUSE_OPTION = "2";
        String EXIT_OPTION = "3";

        System.out.println("Welcome to the game!");
        System.out.printf("%s - start\n", START_OPTION);
        System.out.printf("%s - pause\n", PAUSE_OPTION);
        System.out.printf("%s - exit\n", EXIT_OPTION);

        System.out.print("Your option: ");
    }

    @Override
    public void printInvalidMainMenuInput() {
        System.out.println("You can only start or exit");
    }

    @Override
    public void printStartMenu() {
        System.out.println("Game is running");
    }

    @Override
    public void printPauseMenu() {
        System.out.println("Game is paused");
    }

    @Override
    public void printExitMenu() {
        System.out.println("Game over!");
    }

    @Override
    public void printInvalidInput() {
        System.out.println("Enter a correct option");
    }
}
