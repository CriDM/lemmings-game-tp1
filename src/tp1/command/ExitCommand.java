package tp1.command;

import tp1.logic.Game;
import tp1.logic.gameInterfaces.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ExitCommand extends NoParamsCommand {

	private static final String NAME = Messages.COMMAND_EXIT_NAME;
	private static final String SHORTCUT = Messages.COMMAND_EXIT_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_EXIT_DETAILS;
	private static final String HELP = Messages.COMMAND_EXIT_HELP;

	public ExitCommand(){
		super(NAME, SHORTCUT, DETAILS, HELP);
	}
	
	@Override
	public Command parse(String[] command) {
		if(matchCommand(command[0])) 
			// return new HelpCommand();
			return this;
		
		return null;
	}

	@Override
	public void execute(GameModel game, GameView gameview) {
		game.exit();
	}

}
