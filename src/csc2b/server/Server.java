
/*
 * Class to keep the server running
 * @author Mathonsi MS 222159237
 */

package csc2b.server;

import java.io.IOException;
import java.net.ServerSocket;

public class Server 
{
	ServerSocket ss;
	private boolean running = false;
	
	public Server(int port) {
		try {
			ss = new ServerSocket(port);
			running = true;
			start();
			System.out.println("Server has started");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void start() {
		Thread thread;
		while(running) {
			try {
				thread = new Thread(new MusicHandler(ss.accept()));
				thread.start();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args)
	{
		Server server = new Server(2024);
	}
}
