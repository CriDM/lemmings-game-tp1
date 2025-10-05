package tp1.logic.lemmingRoles;

import tp1.logic.Position;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;

public abstract class AbstractRole implements LemmingRole {

	private String name, shortcut, help;
	
	
	public AbstractRole(String name, String shortcut, String help) {
		this.name = name;
		this.shortcut = shortcut;
		this.help = help;
	}
	
	public AbstractRole parse(String role) {
		if(role.equalsIgnoreCase(name) || role.equalsIgnoreCase(shortcut))
			return this;
		return null;
	}
	
	public String getName() {
		return name;
	}

	public String getShortcut() {
		return shortcut;
	}

	public String getHelp() {
		return help;
	}
	
	public String helpText() {
		return getHelp();
	}
	
	
	@Override
	public boolean equals(Object obj) { // LIKE POSITION EQUALS
		if (this == obj)
			return true;
		//  if (obj == null || getClass() != obj.getClass())
		//	return false;
		AbstractRole other = (AbstractRole) obj;
		return this.getName() == other.getName();
	}
	
}
