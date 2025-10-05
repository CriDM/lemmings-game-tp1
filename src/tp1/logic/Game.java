package tp1.logic;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import tp1.exceptions.GameLoadException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.OffBoardException;
import tp1.logic.gameInterfaces.GameModel;
import tp1.logic.gameInterfaces.GameStatus;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;
import tp1.logic.gameobjects.Wall;
import tp1.logic.lemmingRoles.AbstractRole;
import tp1.logic.lemmingRoles.LemmingRole;
import tp1.logic.lemmingRoles.ParachuterRole;
import tp1.view.Messages;

public class Game implements GameStatus, GameModel, GameWorld {

	public static final int DIM_X = 10;
	public static final int DIM_Y = 10;
	public static final int MAX_LEV = 2;

	private int cycle = 0;
	private boolean isPlaying = true;
	private boolean isExited = false;
	private int numLemToWin = 0;
	private int nLevel;
	GameConfiguration conf = FileGameConfiguration.NONE;
	GameObjectContainer container;

	public boolean isValidPos(Position pos) {
		return !(pos.getRow() < 0 || pos.getRow() >= DIM_X || pos.getCol() < 0 || pos.getCol() >= DIM_Y);
	}

	public boolean isPlaying() {
		return isPlaying;
	}

	public void setPlaying(boolean isPlaying) {
		this.isPlaying = isPlaying;
	}

	int numLemmingsInBoard;

	public Game(int nLevel) {
		this.nLevel = nLevel;
		initGame();
	}

	public void initGame() {
		container = new GameObjectContainer();
		switch (nLevel) {
		default:
		case 0:
			level0();
			break;
		case 1:
			level1();
			break;
		case 2:
			level2();
			break;
		}

	}

	public void initConfGame() {
		container = conf.getGameObjects();
		numLemToWin = conf.numLemmingsToWin();
		cycle = conf.getCycle();
	}

	private void level0() {
		numLemToWin = 2;

		addWalls(1, 8, 2);
		addLemming(new Lemming(this, new Position(0, 9)));
		addWalls(4, 2, 3);
		addLemming(new Lemming(this, new Position(3, 2)));
		addWall(new Wall(new Position(5, 7)));
		addWalls(6, 4, 4);
		addWalls(9, 0, 2);
		addLemming(new Lemming(this, new Position(8, 0)));
		addWalls(9, 8, 2);
		addWalls(8, 8, 1);
		addExitDoor(new ExitDoor(new Position(5, 4)));
	}

	private void level1() {
		level0();
		addLemming(new Lemming(this, new Position(3, 3)));
	}

	// test level
	private void level2() {
		level1();
		addWalls(5, 3, 1);
		addMetalWalls(6, 3, 1);
		addLemming(new Lemming(this, new Position(0, 6)));
		addLemming(new Lemming(this, new Position(0, 6), new ParachuterRole()));
	}

	public void reset(int level) {
		if (conf == FileGameConfiguration.NONE) {
			if (level != -1)
				nLevel = level;
			cycle = 0;
			initGame();
		} else {
			initConfGame();
		}

	}

	public void addLemming(Lemming lemming) {
		container.add(lemming);
	}

	public void removeLemming(Lemming lemming, boolean isAlive) {
		container.removeLem(lemming, isAlive);
	}

	public void addWall(Wall wall) {
		container.add(wall);
	}

	public void addMetalWall(MetalWall wall) {
		container.add(wall);
	}

	public void addWalls(int row, int col, int length) {
		for (int i = 0; i < length; i++) {
			if (col + i < DIM_X) {
				Wall wall = new Wall(new Position(row, col + i));
				addWall(wall);
			}
		}
	}

	public void addMetalWalls(int row, int col, int length) {
		for (int i = 0; i < length; i++) {
			if (col + i < DIM_X) {
				MetalWall MetalWall = new MetalWall(new Position(row, col + i));
				addMetalWall(MetalWall);
			}
		}
	}

	public void addExitDoor(ExitDoor exitDoor) {
		container.add(exitDoor);
	}

	public boolean canFall(Position p) {
		return !container.checkSolid(new Position(p.getRow() + 1, p.getCol()));
	}

	public boolean canWalk(Position p, Direction d) {
		return !container.checkSolid(new Position(p.getRow() + d.getY(), p.getCol() + d.getX()));
	}

	public boolean onExitDoor(Position P) {
		return container.onExitDoor(P);
	}

	public void incrementCycle() {
		cycle++;
		container.update();
		if (container.getNumLemmingsAlive() < 1) {
			terminate();
		}
	}

	public boolean setRole(AbstractRole role, Position pos) throws OffBoardException {
		if (pos.getRow() > -1 && pos.getRow() < DIM_X && pos.getCol() > -1 && pos.getCol() < DIM_Y)
			return container.setRole(role, pos);

		throw new OffBoardException(Messages.ERROR_OFF_BOARD.formatted(pos.getRow(), pos.getCol()));
	}

	public int getCycle() {
		return cycle;
	}

	public String positionToString(int col, int row) {
		return container.positionToString(new Position(row, col));
	}

	@Override
	public boolean playerWins() {
		return getExitedLemmings() >= getLemmingsToWin() && getRemainingLemmings() == 0;
	}

	public boolean isExited() {
		return isExited;
	}

	@Override
	public boolean playerLoses() {
		return !playerWins() && !isExited();
	}

	public String help() {
		return Messages.HELP;
	}

	public void exit() {
		terminate();
		this.isExited = true;
	}

	public void terminate() {
		this.isPlaying = false;
	}

	@Override
	public int getRemainingLemmings() {
		return container.getNumLemmingsAlive();
	}

	@Override
	public int getDeadsLemmings() {
		return container.getNumLemmingsDead();
	}

	@Override
	public int getExitedLemmings() {
		return container.getNumLemmingsWin();
	}

	@Override
	public int getLemmingsToWin() {
		return numLemToWin;
	}

	public boolean checkInteractions(GameObject object) {
		return container.checkInteractions(object);
	}

	@Override
	public void remove(GameObject obj) {
		container.remove(obj);

	}

	public void load(String fileName) throws GameLoadException {
		try {
			conf = new FileGameConfiguration(fileName, this);
			reset(0);
		} catch (GameLoadException gle) {
			throw new GameLoadException(Messages.INVALID_FILE_CONFIGURATION.formatted(fileName), gle);
		}
	}

	public void save(String fileName) throws GameModelException {

		try (FileWriter writer = new FileWriter("./" + fileName + ".txt")) {
			// Usa il metodo toString per ottenere la rappresentazione testuale del gioco
			String space = " ";
			writer.write(cycle + space + container.getNumLemmingsAlive() + space + container.getNumLemmingsDead()
					+ space + container.getNumLemmingsWin() + space + numLemToWin +"\n");
			writer.write(container.toString());
			
		} catch (IOException e) {
			// Solleva un'eccezione personalizzata in caso di errore
			throw new GameModelException("Errore durante il salvataggio del file: " + fileName, e);
		}

	}

}
