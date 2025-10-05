package tp1.logic.gameobjects;

import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.view.Messages;

public class MetalWall extends GameObject {
	public static final String NAME = Messages.METALWALL_NAME;
	public static final String SHORTCUT = Messages.METALWALL_SHORTCUT;

	public MetalWall(Position pos) {
		super(pos, NAME, SHORTCUT);
	}

	public MetalWall() {
		super(NAME,SHORTCUT);
	}
	@Override
	public String getIcon() {
		String strLem = Messages.METALWALL;
		return strLem;
	}

	@Override
	public void update() {
		// TODO fill your code
	}

	@Override
	public boolean isSolid() {
		return true;
	}

	public boolean receiveInteraction(GameItem other) {
		return other.interactWith(this);
	}

	public GameObject parse(String[] words, GameWorld g) throws ObjectParseException {
		if (words[1].equalsIgnoreCase(this.getName())  || words[1].equalsIgnoreCase( this.getShortcut())) {
			try {
				Position myPos = Position.parse(words[0]);

				return new MetalWall(myPos);
			} catch (Exception e) {
				throw new ObjectParseException(e.getCause());
			}
		}
		return null;
	}

}
