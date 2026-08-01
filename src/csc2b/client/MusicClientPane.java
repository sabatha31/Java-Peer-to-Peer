/*
 * The main class/scene which will popup if the user has access, this class
 * communicates with the server
 * @author Mathonsi MS 222159237 CSC2B
 */

package csc2b.client;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.StringTokenizer;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MusicClientPane extends VBox {
	private ConnectionHandler connection; 	//also dont instantiate in this class, only declare the connection class
	
	Button List = new Button("List");
	Label areLabel = new Label("Server files");
	TextArea area = new TextArea();
	String[] names = null;	//variable to hold the fileName incoming from the server
	public MusicClientPane(ConnectionHandler connection) {
		this.connection = connection;
		
		List.setOnAction(e->{
			connection.getPr().println("LIST");	//write the command to the server
            connection.getPr().flush();
            //start a new leasining thread when button clicked
            new Thread(()->{
            	System.out.println("Waiting for list");
            	String msg = connection.bufferReader();	//start listening for the list from the server
            	System.out.println(msg);
            	names = msg.split("#");	//add those incoming names to the names storage, by breaking the string into fileNames
            	
            	Platform.runLater(()->{	//javafx is a Thread on its own, we cannot add javaFx components on another thread, use Platform.runlater
            		for(String s: names) {
            			area.appendText(s);
            		}
            		
            		
            	});
            }).start();
            
		});
		
		HBox hpane1 = new HBox(20);
		Label fileLabel = new Label("Enter file number to download file:");
		TextField fileField = new TextField();
		Button downloadBtn = new Button("Download");
		downloadBtn.setOnAction(e->{
			String number = fileField.getText();
			connection.getPr().println("DOWNLOAD " + number);	//send command and the number being entered to the server
			connection.getPr().flush();
			
			String msg = connection.bufferReader();	//the server is supposed to return the file size
			System.out.println("Client message:" +msg);

			//retrieve the fileName from the fileName storage
			int Number = Integer.parseInt(fileField.getText());
			int reqNum = Number-1; //since it starts at zero we subtract zero
			String fileName = names[reqNum];	//then get that file
			
			System.out.println(fileName); 
			long size = Long.parseLong(msg);
			//then read the incoming file the our specified location
			File incomingFile = new File("data/client/"+fileName);
			try(FileOutputStream fos = new FileOutputStream(incomingFile)){
				int n=0;
				int byteToRead =0;
				byte[] buffer = new byte[1024];
				while(byteToRead != size) {
					n = connection.getDis().read(buffer,0,buffer.length);
					fos.write(buffer,0,n);
					fos.flush();
					byteToRead+=n;
				}
			}
			catch(IOException e2) {}
		});
		
		hpane1.getChildren().addAll(fileLabel,fileField,downloadBtn);
		VBox.getVgrow(this);
		this.setStyle("-fx-font-size: 15");
		this.setPadding(new Insets(20,20,20,20));
		this.getChildren().addAll(List,areLabel,area,hpane1);
		
	}
}
