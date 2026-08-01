/*
 * since the login and client class communicate to the same server we need to establish a 
 * single connection line for them to commicate throuth with the server, not to create new streams
 * on each class
 */

package csc2b.client;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class ConnectionHandler {
	private Socket socket;

	private BufferedReader br;
	private PrintWriter pr;
	private DataInputStream dis;
	public ConnectionHandler(){
		
		
	}	
	
	public boolean OpenConnection() {
		boolean connected = false;
		
		try {
			socket = new Socket("localhost",2024);
			pr = new PrintWriter(socket.getOutputStream());
			br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			connected = true;
			
		} catch (UnknownHostException e) {
			return connected;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			return connected;
		}
		return connected;
	}
	
	public String bufferReader() {
		String msg ="";
		try {
			msg = br.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	public BufferedReader getBr() {
		return br;
	}
	public void setBr(BufferedReader br) {
		this.br = br;
	}
	public PrintWriter getPr() {
		return pr;
	}
	public void setPr(PrintWriter pr) {
		this.pr = pr;
	}
	public DataInputStream getDis() {
		return dis;
	}
	public void setDis(DataInputStream dis) {
		this.dis = dis;
	}
}
