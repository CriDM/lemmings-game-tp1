package tp1.control;

import java.util.Scanner;

import tp1.command.Command;
import tp1.command.CommandGenerator;
import tp1.exceptions.CommandException;
import tp1.logic.Game;
import tp1.logic.gameInterfaces.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

/**
 * Accepts user input and coordinates the game execution logic
 */
public class Controller {

	private Game game;
	private GameView view;

	public Controller(Game game, GameView view) {
		this.game = game;
		this.view = view;
	}

	public void run() {

		view.showWelcome();
		view.showGame();

		while (game.isPlaying()) {

			try {
				String[] userWords = view.getPrompt();
				Command command = CommandGenerator.parse(userWords);
				command.execute(game, view);
			} catch (CommandException e) {

				Throwable cause = e.getCause();
				if (cause != null) {
					view.printError(e.getMessage());
					view.showError(cause.getMessage());
				}else {
					view.showError(e.getMessage());
				}

			}
		}

		view.showEndMessage();

	}

}
