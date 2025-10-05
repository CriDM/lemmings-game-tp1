package tp1.logic.gameInterfaces;

import tp1.logic.Direction;
import tp1.logic.Position;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.Lemming;

public interface GameWorld {
	public boolean onExitDoor(Position P);
	public boolean canFall(Position p) ;
	public boolean canWalk(Position p, Direction d) ;
	public void removeLemming(Lemming lemming, boolean isAlive) ;
	public void remove(GameObject obj);
	public boolean checkInteractions(GameObject object) ;
	
	public  boolean isValidPos(Position pos);

}
