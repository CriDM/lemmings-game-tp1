package tp1.command;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.exceptions.OffBoardException;
import tp1.exceptions.RoleParseException;
import tp1.logic.Position;
import tp1.logic.gameInterfaces.GameModel;
import tp1.logic.lemmingRoles.AbstractRole;
import tp1.logic.lemmingRoles.LemmingRole;
import tp1.logic.lemmingRoles.LemmingRoleFactory;
import tp1.view.GameView;
import tp1.view.Messages;

public class SetRoleCommand extends Command {
	
	private static final String NAME = Messages.COMMAND_SET_ROLE_NAME;
	private static final String SHORTCUT = Messages.COMMAND_SET_ROLE_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_SET_ROLE_DETAILS;
	private static final String HELP = Messages.COMMAND_SET_ROLE_HELP;
	
	
	private Position pos;
	private AbstractRole role;

	public SetRoleCommand() {
		super(NAME, SHORTCUT, DETAILS, HELP);
		// TODO Auto-generated constructor stub
	}
	

	@Override
	public Command parse(String[] command) throws CommandParseException {
		if(matchCommand(command[0])) {
			if(command.length != 4) throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
			try {
				role=LemmingRoleFactory.parse(command[1]);				
				pos=Position.parse(command[2], command[3]);
				return this;
			}
			catch (RoleParseException rpe) {
				throw new CommandParseException(Messages.INVALID_COMMAND_PARAMETERS, rpe);
				
			}
			catch (NumberFormatException nfe) {
			 	throw new CommandParseException(Messages.INVALID_POSITION.formatted
			 		(Messages.POSITION.formatted(command[2], command[3])), nfe);
			 }
			
		}
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public void execute(GameModel game, GameView gameview) throws CommandExecuteException {
			try {
				if(game.setRole(role, pos) ) {
					game.incrementCycle();
					gameview.showGame();
				}else {
					gameview.showError(Messages.SET_ROLE_ERROR.formatted(pos.getRow(), pos.getCol(), role.getName()));
				}
			} catch (OffBoardException obe) {
				throw new CommandExecuteException(Messages.ERROR_COMMAND_EXECUTE, obe);
			}
	}
	
	
	@Override
	public String helpText() {
		StringBuilder buffer = new StringBuilder();
		buffer.append(Messages.LINE.formatted( getDetails() + ": " + getHelp()))
		.append(LemmingRoleFactory.help());
		
		return buffer.toString().trim(); // new line problem
	}

}
