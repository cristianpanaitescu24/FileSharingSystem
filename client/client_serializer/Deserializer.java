package client_serializer;


public class Deserializer {
	private static Deserializer deserializer = null;
	
	private Deserializer() {
		
	}
	
	public static Deserializer getInstance() {
		if(deserializer == null)
			deserializer = new Deserializer();
		return deserializer;
	}
	
	
}
