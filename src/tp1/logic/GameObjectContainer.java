package tp1.logic;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.lemmingRoles.AbstractRole;
import tp1.logic.lemmingRoles.LemmingRole;

public class GameObjectContainer {
	// TODO fill your code

	private List<GameObject> gameObjects;

	private int numLemmingsDead = 0;
	private int numLemmingsOnBoard = 0;
	private int numLemmingsWin = 0;

	public GameObjectContainer() {
		gameObjects = new ArrayList<>();
	}
	


	public GameObjectContainer(List<GameObject> gameObjects, int numLemmingsDead, int numLemmingsOnBoard,
			int numLemmingsWin) {
		super();
		this.gameObjects = gameObjects;
		this.numLemmingsDead = numLemmingsDead;
		this.numLemmingsOnBoard = numLemmingsOnBoard;
		this.numLemmingsWin = numLemmingsWin;
	}

	public String positionToString(Position p) {
		StringBuilder sb = new StringBuilder();

		for (GameObject object : gameObjects) {
			if (object.isInPosition(p))
				sb.append(object.getIcon());
		}

		return sb.toString();
	}

	public void add(Lemming lemming) {
		// check the position before add lemm
		this.gameObjects.add(lemming);
		++numLemmingsOnBoard;
	}

	public void add(GameObject object) {
		this.gameObjects.add(object);
	}

	public void update() {
		for (GameObject object : new ArrayList<>(gameObjects)) {
			object.update();
		}
	}

	public void removeLem(Lemming lem, boolean kill) {
		gameObjects.remove(lem);

		if (kill) {
			++numLemmingsDead;

		} else {
			++numLemmingsWin;
		}

		--numLemmingsOnBoard;
	}
	
	public void remove(GameObject object) {
		gameObjects.remove(object);
	}

	public int getNumLemmingsDead() {
		return numLemmingsDead;
	}

	public int getNumLemmingsAlive() {
		return numLemmingsOnBoard;
	}

	public int getNumLemmingsWin() {
		return numLemmingsWin;
	}
	

	public boolean checkSolid(Position p) {
		for (GameObject object : new ArrayList<>(gameObjects)) {
			if (object.isInPosition(p) && object.isSolid())
				return true;
		}
		return false;
	}
	
	

	public boolean onExitDoor(Position p) {
		for (GameObject object : new ArrayList<>(gameObjects)) {
			if (object.isInPosition(p) && object.isExit())
				return true;
		}

		return false;
	}

	public boolean setRole(AbstractRole role, Position pos) {
		for (GameObject object : new ArrayList<>(gameObjects)) {
			if (object.isInPosition(pos) && object.setRole(role))
				return true;
		}
		return false;
	}
	
	public boolean checkInteractions(GameObject obj) {
		for (GameObject object : new ArrayList<>(gameObjects)) {
			if(object.receiveInteraction(obj)) {
				return true;
			}
		}
		return false;
		
	}



	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		for (GameObject object : gameObjects) {
				sb.append(object.toString());
				sb.append("\n");
		}

		return sb.toString();
	}
	
	

}
