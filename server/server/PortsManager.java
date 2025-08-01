package server;

import java.util.ArrayList;

public class PortsManager {
private static PortsManager portsManager = null;
	
	private static final int LOWER_RANGE = 13301;
	private static final int HIGHER_RANGE = 13350;
	
	private ArrayList<PortEntity> portsList;
	
	private PortsManager() {
		portsList = new ArrayList<PortEntity>();
		for(int port = LOWER_RANGE ; port < HIGHER_RANGE ; port++)
			portsList.add(new PortEntity(port));
	}
	
	public static PortsManager getInstance() {
		if(portsManager == null)
			portsManager = new PortsManager();
		return portsManager;
	}
	
	public int getFirstUnusedPort() {
		for(PortEntity portEntity : portsList)
			if(!portEntity.isUsed())
				return portEntity.getValue();
		
		return -1;
	}
}
