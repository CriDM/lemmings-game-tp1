package tp1.logic.lemmingRoles;

import java.util.Arrays;
import java.util.List;

import tp1.command.Command;
import tp1.exceptions.CommandParseException;
import tp1.exceptions.RoleParseException;
import tp1.view.Messages;

 
public class LemmingRoleFactory {
	
	private static final List<AbstractRole> AVAILABLE_ROLES = Arrays.asList(
			new DownCaverRole(),
			new ParachuterRole(),     
	        new WalkRole()
	    );

	public static AbstractRole parse(String input) throws RoleParseException {
		AbstractRole parsedLemmingRole=null;
		for(AbstractRole lemmingRole : AVAILABLE_ROLES) {
			parsedLemmingRole = lemmingRole.parse(input);
			if(parsedLemmingRole != null) return parsedLemmingRole;
		}
		
		throw new RoleParseException(Messages.UNKNOWN_ROLE.formatted(input));
	};
	
	public static String help() {
		StringBuilder buff = new StringBuilder();
		for(AbstractRole lemmingRole : AVAILABLE_ROLES) {
			 buff.append(Messages.LINE_2TABS.formatted(lemmingRole.helpText())); 
		}
		return buff.toString();
	}
}
