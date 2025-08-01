package logic;

public class FileEntity {
	
	private String 		fileName;
	private String		path;
	private String 		owner;
	private long 		size;
	
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}
	
	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public long getSize() {
		return size;
	}

	public void setSize(long size) {
		this.size = size;
	}

	public FileEntity(String fileName, String owner, long size) {
		this.fileName = fileName;
		this.owner = owner;
		this.size = size;
	}
	
	
}
