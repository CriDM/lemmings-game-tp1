package tp1.logic.lemmingRoles;

import tp1.command.Command;
import tp1.logic.Direction;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;
import tp1.logic.gameobjects.Wall;
import tp1.view.Messages;

public class WalkRole extends AbstractRole {
	
	private static final String NAME = Messages.WALKER_ROL_NAME;
	private static final String SHORTCUT = Messages.WALKER_ROL_SYMBOL;
 	private static final String HELP = Messages.WALKER_ROL_HELP;

 	public WalkRole() {
		super(NAME, SHORTCUT, HELP);
		// TODO Auto-generated constructor stub
	}
    @Override
    public void play(Lemming lemmy) {
    	 lemmy.move();
    }

    @Override
    public String getIcon(Lemming lemmy) {
		  	String strLem = lemmy.getDirection() == Direction.LEFT ? Messages.LEMMING_LEFT : Messages.LEMMING_RIGHT;
		return strLem;}

	@Override
	public void start(Lemming lemming) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public boolean receiveInteraction(GameItem other, Lemming owner) {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public boolean interactWith(Lemming receiver, Lemming owner) {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public boolean interactWith(Wall wall, Lemming owner) {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public boolean interactWith(ExitDoor door, Lemming owner) {
		if(door.isInPosition(owner.getPosition())) {
			owner.win();
			return true;
		}
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public boolean interactWith(MetalWall metalWall, Lemming owner) {
		// TODO Auto-generated method stub
		return false;
	}
	
	
	

	
}
