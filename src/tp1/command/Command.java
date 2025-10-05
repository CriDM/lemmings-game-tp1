package tp1.command;

import tp1.exceptions.CommandExecuteException;
import tp1.exceptions.CommandParseException;
import tp1.logic.Game;
import tp1.logic.gameInterfaces.GameModel;
import tp1.view.GameView;

public abstract class Command {
	String name, shortcut, details, help;
	
	protected boolean matchCommand(String command) {
		return command.equalsIgnoreCase(name) || command.equalsIgnoreCase(shortcut);
	};
	
	public abstract Command parse(String[] command) throws CommandParseException;
	
	public abstract void execute(GameModel game, GameView gameview) throws CommandExecuteException;

	public Command(String name, String shortcut, String details, String help) {
		this.name = name;
		this.shortcut = shortcut;
		this.details = details;
		this.help = help;
	}

	public String getName() {
		return name;
	}

	public String getShortcut() {
		return shortcut;
	}

	public String getDetails() {
		return details;
	}

	public String getHelp() {
		return help;
	}
	
	public String helpText() {
		return getDetails() + ": " + getHelp();
	}

}
