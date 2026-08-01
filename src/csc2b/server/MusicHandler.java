
/*
 * Class to manange client requests
 * @author Mathonsi MS 222159237
 */
package csc2b.server;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

import csc2b.client.ConnectionHandler;

public class MusicHandler implements Runnable {
	Socket socket;
	BufferedReader br;
	PrintWriter pr;
	DataOutputStream dos;
	boolean running = false;
	
	public MusicHandler(Socket socket) {
		this.socket = socket;
		try {
			pr = new PrintWriter(socket.getOutputStream());
			br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		running = true;
		while(running) {
			try {
				String msg = br.readLine();
				StringTokenizer st = new StringTokenizer(msg);
				String command = st.nextToken();
				
				if(command.equals("AUTHENTHICATE")) {
					System.out.println("Authenthicating");
					String name = st.nextToken();
					String password = st.nextToken();
					boolean match = matchLogin(name, password);
					
					pr.println(match);
					pr.flush();
				}
				
				else if(command.equals("LIST")) {
					System.out.println("List command reached");
					StringBuilder sb = new StringBuilder();
					ArrayList<String> list =getFileList();
					System.out.println("Server list: " + list.toString());
					for(String s : list) {
						sb.append(s).append("#");
					}
					System.out.println(sb.toString());
					pr.println(sb.toString());
					pr.flush();
				}
				
				else if(command.equals("DOWNLOAD")) {
					String number = st.nextToken();
					String fileName = idToFileName(number);
					File file = new File("data/server/"+ fileName);
					long size = file.length();
					
					pr.println(size);
					//System.out.println(fileName+ " "+ size);
					pr.flush();
					
					try(FileInputStream fis = new FileInputStream(file)){
						byte[] buffer = new byte[1024];
						int n=0;
						while((n=fis.read(buffer))>0) {
							dos.write(buffer,0,n);
							dos.flush();
						}
					}
					catch(IOException e) {}
				}
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
			
	}

	
	private boolean matchLogin(String userN, String passW)
	{
		boolean found = false;
		
		//Code to search users.txt file for match with userN and passW.
		File userFile = new File("data/server/Users.txt"/*OMITTED - Enter file location*/);
		try
		{
		    Scanner scan = new Scanner(userFile);
		    while(scan.hasNextLine()&&!found)
		    {
			String line = scan.nextLine();
			String lineSec[] = line.split("\\s");
	    		
			//***OMITTED - Enter code here to compare user*** 
			if(userN.equals(lineSec[0]) && passW.equals(lineSec[1])) {
				found = true;
			}
			else {
				return found;
			}
			
		    }
		    scan.close();
		}
		catch(IOException ex)
		{
		    ex.printStackTrace();
		}
		
		return found;
	}
	
	private ArrayList<String> getFileList()
	{
		ArrayList<String> result = new ArrayList<String>();
		
		//Code to add list text file contents to the arraylist.
		File lstFile = new File("data/server/Docs.txt");
		try
		{
			Scanner scan = new Scanner(lstFile);

			//***OMITTED - Read each line of the file and add to the arraylist***
			while(scan.hasNextLine()) {
				String line = scan.nextLine();
				result.add(line);
			}
			
			scan.close();
		}	    
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
		
		return result;
	}
	
	private String idToFileName(String strID)
	{
		String result ="";
		
		//Code to find the file name that matches strID
		File lstFile = new File("data/server/Docs.txt"/*OMITTED - Enter file location*/);
    	try
    	{
    		Scanner scan = new Scanner(lstFile);

    		String line = "";
    		//***OMITTED - Read filename from file and search for filename based on ID***
    		while(scan.hasNextLine()) {
    			line = scan.nextLine();
    			System.out.println(line);
    			StringTokenizer st = new StringTokenizer(line);
    			String number = st.nextToken();
    			System.out.println(number);
    			if(strID.equals(number)) {
    				String fileName = st.nextToken();
    				result = fileName;
    				break;
 
    			}
    			else {
    				System.out.println("File does not exist");
    			}
    		}
    		
    		scan.close();
    	}
    	catch(IOException ex)
    	{
    		ex.printStackTrace();
    	}
		return result;
	}
}
