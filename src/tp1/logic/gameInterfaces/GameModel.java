package tp1.logic.gameInterfaces;

import tp1.exceptions.GameLoadException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Position;
import tp1.logic.lemmingRoles.AbstractRole;
import tp1.logic.lemmingRoles.LemmingRole;

public interface GameModel {
	public boolean isPlaying();
	public void incrementCycle();
	public void exit();
	public void reset(int level);
	public boolean setRole(AbstractRole role, Position pos) throws OffBoardException;
	
	public void load(String fileName) throws GameLoadException;
	public void save(String fileName) throws GameModelException;

}
