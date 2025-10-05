package tp1.logic.gameobjects;

import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.view.Messages;

public class ExitDoor extends GameObject {
	public static final String NAME= Messages.EXITDOOR_NAME;
	public static final String SHORTCUT = Messages.EXITDOOR_SHORTCUT;

	public ExitDoor(Position pos) {
		super(pos,NAME,SHORTCUT);
	}
	
	public ExitDoor() {
		super(NAME,SHORTCUT);
	}

	public Position getPosition() {
		return super.getPosition();
	}

	public void update() {
		// TODO fill your code
	}

	public String getIcon() {
		String strLem = Messages.EXIT_DOOR;
		return strLem;
	}

	@Override
	public boolean isSolid() {
		return false;
	}

	@Override
	public boolean isExit() {
		return true;
	}

	public boolean receiveInteraction(GameItem other) {
		return other.interactWith(this);
  }

	@Override
	public GameObject parse(String[] words, GameWorld g) throws ObjectParseException {
		if (words[1].equalsIgnoreCase(this.getName())  || words[1].equalsIgnoreCase( this.getShortcut())) {
			try {
				Position myPos = Position.parse(words[0]);
				return new ExitDoor(myPos);
			} catch (Exception e) {
				throw new ObjectParseException(e);
			}
		}
		return null;
	}
	 

}
