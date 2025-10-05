package tp1.logic;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import tp1.exceptions.GameLoadException;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.GameObjectFactory;
import tp1.view.Messages;

public class FileGameConfiguration implements GameConfiguration {
	String fileName;
	GameWorld game;

	int cycleNumber;
	int lemmingsInBoard;
	int lemmingsDead;
	int lemmingsExited;
	int lemmingsRequiredToWin;
	List<GameObject> gameObjects;

	public static final GameConfiguration NONE = null;

	public FileGameConfiguration(String fileName, GameWorld game) throws GameLoadException {	
		this.fileName= fileName; this.game= game;
		load();
	}

	public FileGameConfiguration() throws GameLoadException {
		load();
		// TODO Auto-generated constructor stub
	}

	@Override
	public int getCycle() {
		// TODO Auto-generated method stub
		return cycleNumber;
	}

	@Override
	public int numLemmingsInBoard() {
		// TODO Auto-generated method stub
		return lemmingsInBoard;
	}

	@Override
	public int numLemmingsDead() {
		// TODO Auto-generated method stub
		return lemmingsDead;
	}

	@Override
	public int numLemmingsExit() {
		// TODO Auto-generated method stub
		return lemmingsExited;
	}

	@Override
	public int numLemmingsToWin() {
		// TODO Auto-generated method stub
		return lemmingsRequiredToWin;
	}

	@Override
	public GameObjectContainer getGameObjects() { // to fix reset problem -> create a copy
		
 		List<GameObject> newGameObjects = new ArrayList<>();
		
		for(GameObject gameObj : gameObjects) {
			String myObj = gameObj.toString();
			try {
				newGameObjects.add(gameObj.parse(myObj.split(" "), game));
			} catch (ObjectParseException e) {
				System.out.println(e.getMessage());
				
			}
		}

		return new GameObjectContainer(newGameObjects, lemmingsDead, lemmingsInBoard,lemmingsExited );
	}

	private void load() throws GameLoadException {

		gameObjects= new ArrayList<>();

		try (BufferedReader reader = new BufferedReader(new FileReader("./"+fileName+".txt"))) {
			String line;
			String[] firstLineData = null;

			if ((line = reader.readLine()) != null) {
				firstLineData = line.split(" ");

				try {
					if (firstLineData.length != 5) {
						throw new Exception();
					}
					cycleNumber = Integer.parseInt(firstLineData[0]);
					lemmingsInBoard = Integer.parseInt(firstLineData[1]);
					lemmingsDead = Integer.parseInt(firstLineData[2]);
					lemmingsExited = Integer.parseInt(firstLineData[3]);
					lemmingsRequiredToWin = Integer.parseInt(firstLineData[4]);
				} catch (Exception e) {
					throw new GameLoadException(Messages.INVALID_GAME_STATUS.formatted(line));
				}
			}
			
			// Leggi le righe successive che rappresentano oggetti di gioco
			while ((line = reader.readLine()) != null) {
				try {
					GameObject gameObject = GameObjectFactory.parse(line.trim(), game);
					gameObjects.add(gameObject);
				} catch(OffBoardException obe) {
					throw new GameLoadException(Messages.OBJECT_POSITION_OFF_BOARD.formatted(line));
				}
				catch (ObjectParseException obe) {
						throw new GameLoadException(obe.getMessage().formatted(line));
					
				}
				
			}

			// Restituisci i dati letti (ad esempio un oggetto GameData che contiene le
			// informazioni)

		} catch (IOException e) {

			throw new GameLoadException(Messages.FILE_NOT_FOUND.formatted(fileName));
		} 
	}
	// abre el fichero
	// se lee siguiendo el formato esperado, guardando en
	// atributos para poder implementar los getters del interfaz
	// primera línea deberían ser 5 números
	// siguientes deberían poder parsearse con GameObjectFactory
	// si se produce un error se lanza la GameLoadException

}
