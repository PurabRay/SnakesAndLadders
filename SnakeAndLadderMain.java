import java.util.*;

public class SnakeAndLadderMain {
    public static void main(String[] args) {
        Board board = new Board(100);

        board.addSnake(99, 54);
        board.addSnake(70, 55);
        board.addSnake(52, 42);
        board.addSnake(25, 2);
        board.addSnake(95, 72);

        board.addLadder(6, 25);
        board.addLadder(11, 40);
        board.addLadder(60, 85);
        board.addLadder(46, 90);
        board.addLadder(17, 69);

        Dice dice = new Dice(6);
        List<Player> players = Arrays.asList(new Player("Alice"), new Player("Bob"));

        MoveStrategy strategy = new DefaultMoveStrategy();
        SnakeAndLadderGame game = new SnakeAndLadderGame(board, dice, players, strategy);

        game.play();
    }
}
