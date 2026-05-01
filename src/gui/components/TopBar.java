package gui.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class TopBar extends HBox {
    
    public TopBar(String username) {
        super(20);
        setAlignment(Pos.CENTER_LEFT);
        setPadding(new Insets(10, 20, 10, 20));
        getStyleClass().add("header-bar");
        
        Label appLogoTxt = new Label("Executive Canvas");
        appLogoTxt.setStyle("-fx-font-weight: 900; -fx-font-size: 18px; -fx-text-fill: #00796B;");
        appLogoTxt.setPrefWidth(220);
        
        Region topSpacer1 = new Region();
        HBox.setHgrow(topSpacer1, Priority.ALWAYS);
        
        TextField topSearch = new TextField();
        topSearch.setPromptText("🔍 Search broadcasts or files...");
        topSearch.setPrefWidth(400);
        topSearch.setStyle("-fx-background-color: #F3F4F6; -fx-background-radius: 20; -fx-padding: 8 15; -fx-border-color: transparent;");
        
        Region topSpacer2 = new Region();
        HBox.setHgrow(topSpacer2, Priority.ALWAYS);
        
        Label infoIcon = new Label("ⓘ");
        Label gearIcon = new Label("⚙");
        infoIcon.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 18px;");
        gearIcon.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 18px;");

        Label myTopAvatar = AvatarUtil.createAvatar(username);
        myTopAvatar.setMinSize(30, 30);
        myTopAvatar.setMaxSize(30, 30);
        myTopAvatar.setStyle("-fx-font-size: 11px; -fx-background-radius: 15;");
        
        getChildren().addAll(appLogoTxt, topSpacer1, topSearch, topSpacer2, infoIcon, gearIcon, myTopAvatar);
    }
}
