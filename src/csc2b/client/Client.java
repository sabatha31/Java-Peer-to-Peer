package csc2b.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Client extends Application {
	
	public static void main(String[] args) 
	{
		launch();
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		ConnectionHandler connection = new ConnectionHandler();
		Scene scene = new Scene(new VBox(),800,500);
		Login login = new Login(connection,scene);
		scene.setRoot(login);
		primaryStage.setScene(scene);
		primaryStage.show();
	}

}
