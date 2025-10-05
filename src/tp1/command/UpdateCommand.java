package tp1.command;

import tp1.logic.Game;
import tp1.logic.gameInterfaces.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class UpdateCommand extends NoParamsCommand {

	private static final String NAME = Messages.COMMAND_UPDATE_NAME;
	private static final String SHORTCUT = Messages.COMMAND_UPDATE_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_UPDATE_DETAILS;
	private static final String HELP = Messages.COMMAND_UPDATE_HELP;

	public UpdateCommand(){
		super(NAME, SHORTCUT, DETAILS, HELP);
	}
	
	@Override 
	protected boolean matchCommand(String command) {
		return super.matchCommand(command)  || command.trim().isBlank();
	};
	
	@Override
	public Command parse(String[] command) {
		if(matchCommand(command[0])) 
			// return new HelpCommand();
			return this;
		
		return null;
	}


	@Override
	public void execute(GameModel game, GameView gameview) {
		game.incrementCycle();
		gameview.showGame();
	}

}
