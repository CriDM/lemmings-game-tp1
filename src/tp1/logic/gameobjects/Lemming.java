package tp1.logic.gameobjects;

import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.exceptions.RoleParseException;
import tp1.logic.Direction;

import tp1.logic.Game;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.logic.lemmingRoles.*;
import tp1.view.Messages;

public class Lemming extends GameObject {

	public static final String NAME = Messages.LEMMING_NAME;
	public static final String SHORTCUT = Messages.LEMMING_SHORTCUT;

	private GameWorld game;
	private AbstractRole role = new WalkRole();

	private Direction direction = Direction.RIGHT;
	private int fallForce = 0;

	public void setFallForce(int fallForce) {
		this.fallForce = fallForce;
	}

	public int getFallForce() {
		return fallForce;
	}

	public Lemming(GameWorld game, Position pos, AbstractRole role) {
		this(game, pos);
		this.role = role;
	}

	public Lemming(GameWorld game, Position pos) {
		super(pos, NAME, SHORTCUT);
		this.game = game;

		role.start(this);
	}
	
	public Lemming() {
		super(NAME,SHORTCUT);
	}

	public Position getPosition() {
		return super.getPosition();
	}

	private void changeDir(Direction newDir) {
		this.direction = newDir;
	}

	private void changeDir() {
		direction = this.direction == Direction.RIGHT ? Direction.LEFT : Direction.RIGHT;
	}

	public Direction getDirection() {
		return direction;
	}

	public void walk() {
		if (fallForce > 2)
			kill();
		fallForce = 0;
		Position myPos = getPosition();

		int newCol = myPos.getCol() + this.direction.getX();

		if (newCol < Game.DIM_X && newCol >= 0)
			myPos.setCol(newCol);
		else
			changeDir();
	}

	public void fall() {
		Position myPos = getPosition();
		Direction newDirection = Direction.DOWN;
		int newRow = myPos.getRow() + newDirection.getY();

		++fallForce;
		if (newRow < Game.DIM_Y && newRow >= 0)
			myPos.setRow(newRow);
		else
			kill();
	}

	public boolean canFall(Position pos) {
		return game.canFall(pos);
	}

	public boolean canWalk(Position pos, Direction dir) {
		return game.canWalk(pos, dir);
	}

	public void moveUp() {
		Position myPos = getPosition();
		Direction newDirection = Direction.UP;
		int newRow = myPos.getRow() + newDirection.getY();

		myPos.setRow(newRow);
	}

	public void move() {
		Position myPos = getPosition();

		// checkInteractions();

		if (canFall(myPos))
			fall();
		else if (canWalk(myPos, this.direction))
			walk();
		else {
			if (fallForce > 2)
				kill();
			else
				changeDir();
		}
	}

	private void kill() {
		game.removeLemming(this, true);
	}

	public void win() {
		game.removeLemming(this, false);
	}

	@Override
	public String getIcon() {
		return role.getIcon(this);
	}

	@Override
	public boolean isSolid() {
		return false;
	}

	@Override
	public void update() {
		if (!checkInteractions())
			role.play(this);
	}

	public void disableRole() {
		setRole(new WalkRole());
	}

	@Override
	public boolean setRole(AbstractRole role) {
		// !! ERRORE
		if (this.role.equals(role)) {
			return false;
		}
		this.role = role;
		this.role.start(this);
		return true;
	}

	public boolean checkInteractions() {
		return game.checkInteractions(this);
	}

	@Override
	public boolean interactWith(Lemming lemming) {
		// TODO Auto-generated method stub
		return super.interactWith(lemming);
	}

	@Override
	public boolean interactWith(Wall wall) {
		// TODO Auto-generated method stub

		return role.interactWith(wall, this);
	}

	@Override
	public boolean interactWith(ExitDoor door) {

		return role.interactWith(door, this);
	}

	@Override
	public boolean interactWith(MetalWall wall) {
		// TODO Auto-generated method stub

		return role.interactWith(wall, this);
	}

	public void descructWall(Wall wall) {
		game.remove(wall);
	}

	@Override
	public String toString() {
		String space = " ";
		return super.toString() + space + direction + space + fallForce + space + this.role.getName();
	}

	@Override

	public GameObject parse(String[] words, GameWorld newGame) throws ObjectParseException {

		if (words[1].equalsIgnoreCase(this.getName()) || words[1].equalsIgnoreCase(this.getShortcut())) {
			try {
				Position myPos = Position.parse(words[0]);
				Lemming newLemming = new Lemming(newGame, myPos);
				Direction newDir;
				try {
					newDir = Direction.valueOf(words[2].trim().toUpperCase());
					newLemming.changeDir(newDir);
				} catch (Exception e) {
					throw new ObjectParseException(Messages.UNKNOWN_OBJECT_DIRECTION);
				}

				if (newDir != Direction.RIGHT && newDir != Direction.LEFT)
					throw new ObjectParseException(Messages.INVALID_LEMMING_DIRECTION);
				;

				try {
					int newFallForce = Integer.parseInt(words[3]);
				} catch (NumberFormatException e) {
					throw new ObjectParseException(Messages.INVALID_HEIGHT);
				}

				try {
					AbstractRole newRole = LemmingRoleFactory.parse(words[4]);
					newLemming.setRole(newRole);
				} catch (RoleParseException rpe) {
					throw new ObjectParseException(Messages.INVALID_LEMMING_ROLE);
				}

				return newLemming;
			} catch (Exception e) {
				throw new ObjectParseException(e.getMessage());
			}
		}
		return null;
	}

}
