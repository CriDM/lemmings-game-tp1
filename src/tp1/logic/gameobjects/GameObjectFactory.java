package tp1.logic.gameobjects;

import java.util.Arrays;
import java.util.List;

import tp1.command.Command;
import tp1.command.ExitCommand;
import tp1.command.HelpCommand;
import tp1.command.LoadCommand;
import tp1.command.ResetCommand;
import tp1.command.SetRoleCommand;
import tp1.command.UpdateCommand;
import tp1.exceptions.ObjectParseException;
import tp1.exceptions.OffBoardException;
import tp1.logic.Game;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameWorld;
import tp1.view.Messages;

public class GameObjectFactory {
	// lista constante de GameObject’s disponibles
	private static final List<GameObject> AVAILABLE_GAMEOBJECT = Arrays.asList(
			new Lemming(),
			new Wall(),
			new MetalWall(),
			new ExitDoor()
	        // ...
	    );
	
	
	public static GameObject parse(String line, GameWorld game) throws ObjectParseException, OffBoardException {
		String[] words = line.trim().split("\\s+");
		GameObject gameObjectParsed = null;
		for(GameObject gameObject: AVAILABLE_GAMEOBJECT) {	
			gameObjectParsed= gameObject.parse(words,game);
			if(gameObjectParsed != null) {
				Position myPos= gameObjectParsed.getPosition();
				if(!game.isValidPos(myPos)) throw new OffBoardException(Messages.ERROR_OFF_BOARD.formatted(myPos.getRow(), myPos.getCol()));
				return gameObjectParsed;
			}
		}
		
		throw new ObjectParseException(Messages.UNKNOWN_GAME_OBJECT);
		
	}
}
