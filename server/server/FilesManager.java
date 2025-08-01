package server;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;

public class FilesManager {
	private static final String FILES_DATABASE_FILE = "server/database/files.txt";
	
	private static final int FILE_DESCRIPTOR_SIZE = 3;
	
	private static FilesManager filesManager = null;
	
	private ArrayList<FileEntity> filesList; 
	
	private FilesManager() {
		filesList = new ArrayList<FileEntity>();
		
		// Open the file
		FileInputStream fstream;
		try {
			fstream = new FileInputStream(FILES_DATABASE_FILE);
			
			BufferedReader br = new BufferedReader(new InputStreamReader(fstream));

			String strLine;

			//Read File Line By Line
			while ((strLine = br.readLine()) != null)   {
			  // Print the content on the console  
			System.out.println (strLine);
			  
			String[] split = strLine.split(" ");
			if(split.length == FILE_DESCRIPTOR_SIZE)
				filesList.add(new FileEntity(split[0], split[1], Long.parseLong(split[2])));
			}

			//Close the input stream
			br.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static FilesManager getInstance() {
		if(filesManager == null)
			filesManager = new FilesManager();
		return filesManager;
	}
	
	public boolean addFile(FileEntity file) {
		for(FileEntity f : filesList)
			if(file.getFileName().equals(f.getFileName())) {
				if(file.getSize() == f.getSize()) {
					return false;
				}
				else {
					f.setSize(file.getSize());
					return true;
				}
			}
		filesList.add(file);
		return true;
	}
	
	public long getFileSize(FileEntity file) {
		for(FileEntity f : filesList)
			if(file.getFileName().equals(f.getFileName())) {
				return f.getSize();
			}
		return -1;
		
	}
	
	public void saveData() {
		PrintWriter writer;
		try {
			writer = new PrintWriter(FILES_DATABASE_FILE, "UTF-8");
			for(FileEntity file : filesList)
				writer.println(file.toString());
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
