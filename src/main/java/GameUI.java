import java.util.Scanner;

public class GameUI {
    private final GameEngine engine;
    private final Scanner scanner;

    public GameUI(GameEngine engine, Scanner scanner) {
        this.engine = engine;
        this.scanner = scanner;
    }

    public void start() {
        // duplicate while which contained isGameOver but not hasUserQuit and combined them into one while loop
        while (!engine.isGameWon() && !engine.hasUserQuit() && !engine.isGameOver()) {
            System.out.print("Guess a number between " + engine.getMin() + " and " + engine.getMax() + " (or negative to exit): ");

            int guess = Utils.readInt(scanner);

            GuessResult result = engine.makeGuess(guess);
            System.out.println(result.getMessage());
        }
    }
}
