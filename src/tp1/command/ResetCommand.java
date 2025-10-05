package tp1.command;

import tp1.logic.Game;
import tp1.logic.gameInterfaces.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ResetCommand extends Command {

	private static final String NAME = Messages.COMMAND_RESET_NAME;
	private static final String SHORTCUT = Messages.COMMAND_RESET_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_RESET_DETAILS;
	private static final String HELP = Messages.COMMAND_RESET_HELP;

	private String level = "";

	public ResetCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
	}

	@Override
	public Command parse(String[] command) {
		if (matchCommand(command[0])) {
			if (command.length > 1) {
				level = command[1];
			}else {
				level = "";
			}
				
			return this;
		}
		return null;
	}

	@Override
	public void execute(GameModel game, GameView gameview) {
		int lev=-1;
		if(!level.trim().isBlank()) {
			try {
				lev= Integer.parseInt(level);
			}catch (NumberFormatException e) {
				gameview.showError(Messages.COMMAND_RESET_ERROR_LEVEL); // Non è un numero valido
			}
		}
		
		if(lev>Game.MAX_LEV) {
			lev=-1;
			gameview.showError(Messages.COMMAND_RESET_ERROR_LEVEL);
		}else {
			game.reset(lev);
			gameview.showGame();
		}
		
	}

}
