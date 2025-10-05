package tp1.command;

import java.util.Arrays;
import java.util.List;

import tp1.exceptions.CommandParseException;
import tp1.view.Messages;

public class CommandGenerator {
	private static final List<Command> AVAILABLE_COMMANDS = Arrays.asList(
			new SetRoleCommand(),
	        new UpdateCommand(),
	        new ResetCommand(),
	        new LoadCommand(),
	        new SaveCommand(),
	        new HelpCommand(),
	        new ExitCommand()
	        // ...
	    );
	
	 public static Command parse(String[] commandWords) throws CommandParseException {
		Command parsedCommand = null;
		for(Command command : AVAILABLE_COMMANDS) {
			parsedCommand = command.parse(commandWords);
			if(parsedCommand != null) return parsedCommand;
		}
		throw new CommandParseException(Messages.UNKNOWN_COMMAND.formatted(commandWords[0]));
	}
	 
	 public static String commandHelp() {
		//return Messages.HELP;
		 
		StringBuilder str = new StringBuilder(Messages.HELP_AVAILABLE_COMMANDS).append("\n");
		
		for(Command command: AVAILABLE_COMMANDS) {
			str.append(Messages.LINE_TAB.formatted(command.helpText()));
			
			
		}
		 return str.toString();
	 }

}

