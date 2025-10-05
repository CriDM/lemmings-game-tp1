package tp1.logic;

import tp1.exceptions.CommandParseException;
import tp1.view.Messages;

/**
 * 
 * Immutable class to encapsulate and manipulate positions in the game board
 * 
 */
public class Position {

	private int col;
	private int row;

	public Position(int row, int col) {
		this.col = col;
		this.row = row;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return col == other.col && row == other.row;
	}

	public int getCol() {
		return col;
	}

	public void setCol(int col) {
		this.col = col;
	}

	public int getRow() {
		return row;
	}

	public void setRow(int row) {
		this.row = row;
	}

	@Deprecated
	private static boolean isValid(String firstPart, String secondPart) {
		if (firstPart.length() != 1 || !Character.isLetter(firstPart.charAt(0))) {
			return false;
		}
		try {
			Integer.parseInt(secondPart);
		} catch (NumberFormatException e) {
			return false; // Non è un numero valido
		}
		return true; // Input valido

	}

	public static Position parse(String row, String col) {
		// row= row.toUpperCase(); -> remove cause test fail 02_1
		// if(!isValid(row,col)) return null; -> useExeption

		return new Position(row.charAt(0) - 'A', Integer.parseInt(col) - 1);

	}

	public static Position parse(String string) throws Exception {
		String[] numbers = string.replace("(", "").replace(")", "").split(",");
		// Converti le stringhe in numeri interi
		try {
			
			int number1 = Integer.parseInt(numbers[0]);
			int number2 = Integer.parseInt(numbers[1]);
			
			return new Position(number1, number2);
		}catch(NumberFormatException e) {
			throw new Exception(Messages.INVALID_OBJECT_POSITION);
		}

		
	}
}
