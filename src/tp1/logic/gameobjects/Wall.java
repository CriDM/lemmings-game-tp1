package tp1.logic.gameobjects;

import tp1.exceptions.CommandParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.view.Messages;

public class Wall extends GameObject {
	public static final String NAME= Messages.WALL_NAME;
	public static final String SHORTCUT = Messages.WALL_SHORTCUT;

	public Wall(Position pos) {
		super(pos, NAME,SHORTCUT);
	}
	public Wall() {
		super(NAME,SHORTCUT);
	}

	@Override
	public String getIcon() {
		String strLem = Messages.WALL;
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
	
	
	public boolean receiveInteraction(GameItem obj) {
		return obj.interactWith(this);
	}

	@Override
	public GameObject parse(String[] words, GameWorld g) throws ObjectParseException {
		if (words[1].equalsIgnoreCase(this.getName())  || words[1].equalsIgnoreCase( this.getShortcut())) {
			try {				
				Position myPos = Position.parse(words[0]);
				return new Wall(myPos);
			}catch (Exception e) {
			 	throw new ObjectParseException(e);
			 }
		}
		return null;
	}
	
	

}
