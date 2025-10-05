package tp1.logic.gameobjects;

import tp1.exceptions.CommandParseException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.logic.lemmingRoles.AbstractRole;
import tp1.logic.lemmingRoles.LemmingRole;
import tp1.view.Messages;

public abstract class GameObject implements GameItem {

	private Position pos;
	private String name, shortcut;

	public GameObject(Position pos, String name, String shortcut) {
		this.pos = pos;
		this.name = name;
		this.shortcut = shortcut;
	}
	
	public GameObject(String name, String shortcut) {
		this.name = name;
		this.shortcut = shortcut;
	};
	

	public String getName() {
		return name;
	}

	public String getShortcut() {
		return shortcut;
	}

	public boolean isInPosition(Position aux) {
		return pos.equals(aux);
	}

	public Position getPosition() {
		return pos;
	}

	public abstract GameObject parse(String[] words, GameWorld newGame) throws ObjectParseException;

	public abstract void update();

	public abstract String getIcon();

	public abstract boolean isSolid();

	public boolean isExit() {
		return false;
	};

	public boolean setRole(AbstractRole role) {
		return false;
	}

 	public boolean receiveInteraction(GameItem other) {
		return false;
	};

	@Override
	public boolean interactWith(Lemming lemming) {
		return false;
	}

	@Override
	public boolean interactWith(Wall wall) {
		return false;
	}

	@Override
	public boolean interactWith(ExitDoor door) {
		return false;
	}

	@Override
	public boolean interactWith(MetalWall door) {
		return false;
	}

	@Override
	public String toString() {
		return Messages.POSITION.formatted(pos.getRow(), pos.getCol()) + " " + this.getName();
	}

}
