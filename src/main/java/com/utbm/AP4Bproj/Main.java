/**
 * 
 */
package com.utbm.AP4Bproj;

import com.utbm.AP4Bproj.controller.MenuPrincipalController;
import com.utbm.AP4Bproj.controller.NavigateurScene;
import com.utbm.AP4Bproj.view.MenuPrincipal;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * 
 */
public class Main extends Application{
	@Override
	public void start(Stage stage) throws Exception {
		MenuPrincipal view = new MenuPrincipal();
		Scene scene = new Scene(view.getRoot());
		scene.setFill(Color.LIGHTBLUE);
		
		NavigateurScene navigateur = new NavigateurScene(scene);
		new MenuPrincipalController(view, navigateur);
		stage.setTitle("Aventurier AP4B");
		stage.setWidth(800);
		stage.setHeight(600);
		stage.setScene(scene);
		stage.show();
}
	public static void main(String[] args) {
		launch(args);
	}
}
