package application;
	
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;


public class Main extends Application {
	String URL_DOCUMENT = "Assets/data.txt";  // Constante

	MenuBar menuBar;
	Menu menuFichier;
	Menu menuAide;
	MenuItem menuItemOuvrir;
	MenuItem menuItemSauvegarder;
	MenuItem menuItemQuitter;
	
	BorderPane root;
	Scene scene;
	ArrayList<Photo> lstImages;
	
	ScrollPane panneauGlissable;
	FlowPane corpsImages;
	
	HBox hboxPied;
	Button btnZoomIn;
	Button btnZoomOut;
	Label lblImgChoisie;
	
	int imgChoisie = 0;
	
	Alert fenetreImage;	
	
	@Override
	public void start(Stage primaryStage) {
		try {					
			genererComposants();
			configurerComposants();
			assemblerComposants();
			primaryStage.setScene(scene);
			primaryStage.setResizable(false);
			primaryStage.setTitle("Galerie Photo des monuments les plus impressionnants!");
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void genererComposants() {
		menuBar = new MenuBar();
		menuFichier = new Menu("Fichier");
		menuAide = new Menu("Aide");
		menuItemOuvrir = new MenuItem("Ouvrir");
		menuItemSauvegarder = new MenuItem("Sauvegarder");
		menuItemQuitter = new MenuItem("Quitter");

		root = new BorderPane();
		scene =  new Scene(root,845,600);
		corpsImages = new FlowPane();
		panneauGlissable = new ScrollPane();
		lstImages = listePhotos(URL_DOCUMENT);
		
		btnZoomIn = new Button("Zoom In");
		btnZoomOut = new Button("Zoom Out");
		lblImgChoisie = new Label("Image "+imgChoisie+ " selectionnée.");
		hboxPied = new HBox(5);
	}
	
	public void configurerComposants() {
		root.setMargin(panneauGlissable,new Insets(5.0));
		corpsImages.setHgap(5.0);
		corpsImages.setVgap(5.0);
		panneauGlissable.setFitToWidth(true);
		hboxPied.setPadding(new Insets(5));
		HBox.setHgrow(lblImgChoisie, Priority.ALWAYS);
	}
	
	public void assemblerComposants() {

		menuFichier.getItems().addAll(menuItemOuvrir,menuItemSauvegarder,menuItemQuitter);
		menuBar.getMenus().addAll(menuFichier,menuAide);
		root.setTop(menuBar);
		
		Iterator<Photo> it = lstImages.iterator();
		while(it.hasNext()) {
			corpsImages.getChildren().add(it.next().getImageView());
		}
		panneauGlissable.setContent(corpsImages);
		hboxPied.getChildren().addAll(btnZoomIn,btnZoomOut,lblImgChoisie);
		root.setCenter(panneauGlissable);
		root.setBottom(hboxPied);
		
	}
	
	public ArrayList<Photo> listePhotos(String lien) {
		ArrayList<Photo> lstPhotos = new ArrayList<Photo>();
		String lnDoc;  // Utilisé pour parcourir ligne par ligne le document texte		
		try {
			FileReader fReader = new FileReader(lien);
			BufferedReader br = new BufferedReader(fReader);
			try {
				while((lnDoc = br.readLine()) != null) {
					String[] valeursParLigne = lnDoc.split(";");
					String urlImage = valeursParLigne[0];
					String auteur = valeursParLigne[1];
					String description = valeursParLigne[2];
					String titre = valeursParLigne[3];
					Photo photo = new Photo(urlImage,auteur,description,titre);
					lstPhotos.add(photo);
					photo.setNoImage(lstPhotos.indexOf(photo));
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return lstPhotos;
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
