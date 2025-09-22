import java.util.*;

public class SnakeAndLadderGame {
    private Board board;
    private Dice dice;
    private Queue<Player> players;
    private MoveStrategy moveStrategy;

    public SnakeAndLadderGame(Board board, Dice dice, List<Player> players, MoveStrategy moveStrategy) {
        this.board = board;
        this.dice = dice;
        this.players = new LinkedList<>(players);
        this.moveStrategy = moveStrategy;
    }

    public void play() {
        boolean winnerFound = false;

        while (!winnerFound) {
            Player currentPlayer = players.poll();
            int newPos = moveStrategy.move(currentPlayer, dice, board);

            currentPlayer.setPosition(newPos);

            if (newPos == board.getSize()) {
                System.out.println(currentPlayer.getName() + " wins!");
                winnerFound = true;
            }

            players.offer(currentPlayer);
        }
    }
}
