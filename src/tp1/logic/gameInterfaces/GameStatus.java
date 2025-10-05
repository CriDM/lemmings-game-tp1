package tp1.logic.gameInterfaces;

public interface GameStatus {
	
	public String positionToString(int x, int y);

	public int getCycle();

	public int getRemainingLemmings();
	public int getDeadsLemmings();
	public int getExitedLemmings();
	public int getLemmingsToWin();
	
	public boolean playerWins();

	public boolean playerLoses();
}
