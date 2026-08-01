
/*
 * Login class, authorized by the server, separating login from the main class,
 * because we dont want a user to use our program if they are not registered
 * @author Mathonsi MS 222159237 CSC2B
 */

package csc2b.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Login extends VBox{

	ConnectionHandler connection;  //declare the connection class to open the streams
	GridPane gpane = new GridPane();
	
	Label header = new Label("LogIn");
	Button connect = new Button("Connect");
	Label coonectLbl = new Label();
	Label passLbl = new Label("Enter password");
	Label nameLal = new Label("Enter username");
	TextField passField = new TextField();
	TextField nameField = new TextField();
	Button passButton = new Button("Login");
	Label approvedLbl = new Label();
	
	//since the connection class is shared across multiple classes, we pass it and call it on the main
	public Login(ConnectionHandler connection,Scene scene) {	//also pass a scene to change the scene when user is admited
		this.connection = connection;
		
		gpane.add(connect, 0, 0);
		gpane.add(coonectLbl, 1, 0);
		gpane.add(nameLal, 0, 1);
		gpane.add(nameField, 1, 1);
		gpane.add(passLbl, 0, 2);
		gpane.add(passField, 1, 2);
		gpane.add(passButton,1,3);
		gpane.add(approvedLbl, 2, 3);
		
		gpane.setHgap(15);
		gpane.setVgap(20);
		gpane.setAlignment(Pos.CENTER);
		gpane.setStyle("-fx-font-size: 15");
		
		header.setStyle("-fx-font-size: 30; -fx-font-weight: bold");
		header.setAlignment(Pos.CENTER);
		
		this.getChildren().addAll(header,gpane);
		
		connect.setOnAction(e->{
				boolean connected = connection.OpenConnection();	//establish connection to the server on the button click
				if(connected) {
					coonectLbl.setText("Connected");
				}
				else {
					coonectLbl.setText("Could not connect");
				}
			
		});
		
		passButton.setOnAction(e->{
			String name = nameField.getText();
			String password = passField.getText();
			
			connection.getPr().println("AUTHENTHICATE " + name+ " "+ password); //send the name and password to the server to the validated
			connection.getPr().flush();
			
			new Thread(()->{
					String msg = connection.bufferReader();	//received incoming responce from the server
					System.out.println("Waiting to authenticate user");
					if(msg.equalsIgnoreCase("true")) {		//if user ia authenthicated or exists
						MusicClientPane client = new MusicClientPane(connection);	//we dive then access to the main class, and pass the shared connection class
						System.out.println("User Authenthicated");
						Platform.runLater(()->{
							scene.setRoot(client);	//then change the scene from the login to the main scene
						});
						
					}
					else {
						Platform.runLater(()->{	//if user does not exist, they cannot enter the main class
							approvedLbl.setText("Access denied");
						});
						
					}
				
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
			}).start();
			
		});
	}

}
