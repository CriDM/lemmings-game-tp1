package tp1.logic.lemmingRoles;

import tp1.logic.Position;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;
import tp1.logic.gameobjects.Wall;
import tp1.view.Messages;

public class ParachuterRole extends AbstractRole {
	

	private static final String NAME = Messages.PARACHUTE_ROL_NAME;
	private static final String SHORTCUT = Messages.PARACHUTE_ROL_SYMBOL;
 	private static final String HELP = Messages.PARACHUTE_ROL_HELP;
 	
 	public ParachuterRole( ) {
		super(NAME, SHORTCUT, HELP);
	}
 	

	@Override
	public void start(Lemming lemming) {
		lemming.setFallForce(0);
		if(!lemming.canFall(lemming.getPosition())) {
			lemming.disableRole();
		}
	}

	@Override
	public void play(Lemming lemming) { 
		if (lemming.canFall(lemming.getPosition())) {
			lemming.fall();
			lemming.setFallForce(0);
		} else {
			lemming.disableRole();
			lemming.move();
		}
	
	}

	@Override
	public String getIcon(Lemming lemming) {
		return Messages.LEMMING_PARACHUTE;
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
		// TODO Auto-generated method stub
		return false;
	}


	@Override
	public boolean interactWith(MetalWall metalWall, Lemming owner) {
		// TODO Auto-generated method stub
		return false;
	}
	
	
}
