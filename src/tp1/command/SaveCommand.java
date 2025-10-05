package tp1.command;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.exceptions.GameLoadException;
import tp1.exceptions.GameModelException;
import tp1.exceptions.RoleParseException;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameModel;
import tp1.logic.lemmingRoles.LemmingRoleFactory;
import tp1.view.GameView;
import tp1.view.Messages;

public class SaveCommand extends Command {
	

	private static final String NAME = Messages.COMMAND_SAVE_NAME;
	private static final String SHORTCUT = Messages.COMMAND_SAVE_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_SAVE_DETAILS;
	private static final String HELP = Messages.COMMAND_SAVE_HELP;
	
	private String fileName="";

	public SaveCommand( ) {
		super(NAME, SHORTCUT, DETAILS, HELP);
	}
	
	@Override
	public Command parse(String[] command) throws CommandParseException {
		if(matchCommand(command[0])) {
			if(command.length != 2) throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
			fileName = command[1];
			return this;	
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void execute(GameModel game, GameView gameview) throws CommandExecuteException {
		try {
			game.save(fileName);
			gameview.showMessage(Messages.FILE_CORRECTLY_SAVE.formatted(fileName));
			
		} catch (GameModelException e) {
			// TODO Auto-generated catch block
			throw new CommandExecuteException(e.getMessage(), e.getCause());
		}

	}

}
