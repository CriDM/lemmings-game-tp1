package tp1.logic.lemmingRoles;

import tp1.logic.Position;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;
import tp1.logic.gameobjects.Wall;
import tp1.view.Messages;

public class DownCaverRole extends AbstractRole {

	private static final String NAME = Messages.DOWNCAVER_ROL_NAME;
	private static final String SHORTCUT = Messages.DOWNCAVER_ROL_SYMBOL;
	private static final String HELP = Messages.DOWNCAVER_ROL_HELP;

	public DownCaverRole() {
		super(NAME, SHORTCUT, HELP);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void start(Lemming lemming) {
		if (lemming.canFall(lemming.getPosition())) {
			lemming.disableRole();
		}
	}

	@Override
	public void play(Lemming lemming) {
		// COmmenti per portare il checkinteraction in lemming - update
		// if (!lemming.checkInteractions()) {
		lemming.fall();
		lemming.setFallForce(0);
		if (!lemming.checkInteractions()
		// && (lemming.canFall(lemming.getPosition()))
		) {
			lemming.disableRole();

		}
	}

	@Override
	public String getIcon(Lemming lemming) {
		return Messages.LEMMING_DOWN_CAVER;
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
		if (wall.isInPosition(owner.getPosition())) {
			owner.descructWall(wall);
			return true;
		}
		return false;
	}

	@Override
	public boolean interactWith(ExitDoor door, Lemming owner) {
		if (door.isInPosition(new Position(owner.getPosition().getRow() + 1, owner.getPosition().getCol()))) {
			owner.disableRole();
			owner.move();
			return true;
		}
		return false;
	}

	@Override
	public boolean interactWith(MetalWall metalWall, Lemming owner) {
		if (metalWall.isInPosition(new Position(owner.getPosition().getRow(), owner.getPosition().getCol()))) {
			owner.moveUp();
			owner.disableRole();
			owner.move();
			return true;
		}
		return false;
	}

}
