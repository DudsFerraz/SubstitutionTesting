public class PlayerSwap {
    private final Player playerIn;
    private final Player playerOut;

    public PlayerSwap(Player playerIn, Player playerOut) {
        this.playerIn = playerIn;
        this.playerOut = playerOut;
    }

    public Player getPlayerIn() {
        return playerIn;
    }

    public Player getPlayerOut() {
        return playerOut;
    }
}