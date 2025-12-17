package application;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.StageStyle;

public class Photo {
	private Alert panneau;
	private ImageView imgView;
	private Image img;
	private String urlImage;
	private String auteurImage;
	private String descriptionImage;
	private String titreImage;
	private int noImg;
	
	public Photo(String lien, String auteur, String description, String titre) {
		this.urlImage = lien;
		this.auteurImage = auteur;
		this.descriptionImage = description;
		this.titreImage = titre;
		this.img = new Image(lien, 200.0, 200.0, false,false);
		this.imgView = new ImageView(img);
		imgView.setFocusTraversable(true);
		imgView.setOnMouseClicked((event)->{
			agrandirImage();
		});
	}
	
	public void setNoImage(int num) {
		this.noImg = num;
	}
	
	public int getNoImage() {
		return this.noImg;
	}
	
	public ImageView getImageView() {
		return this.imgView;
	}
	
	public String getDescription() {
		return this.descriptionImage;
	}
	
	public String getAuteur() {
		return this.auteurImage;
	}
	
	public String getLien() {
		return this.urlImage;
	}
	
	public void agrandirImage() {
		
		panneau = new Alert(AlertType.INFORMATION);
		panneau.setGraphic(new ImageView(new Image(this.urlImage,350,200,true,false)));
		panneau.setTitle(titreImage);
		panneau.setContentText("Par "+auteurImage+" :\n"+descriptionImage);
//		panneau.initStyle(StageStyle.UNDECORATED);
		panneau.setHeaderText("");
		panneau.setHeight(500);
		panneau.setWidth(500);
		panneau.showAndWait();
	}


}
