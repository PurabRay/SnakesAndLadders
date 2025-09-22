public class DefaultMoveStrategy implements MoveStrategy {
    @Override
    public int move(Player player, Dice dice, Board board) {
        int roll = dice.roll();
        int newPos = player.getPosition() + roll;

        if (newPos > board.getSize()) {
            System.out.println(player.getName() + " rolled " + roll 
                               + " but stays at " + player.getPosition());
            return player.getPosition();
        }

        System.out.println(player.getName() + " rolled " + roll 
                           + " and moved from " + player.getPosition() 
                           + " to " + newPos);

        return board.getNextPosition(newPos);
    }
}
