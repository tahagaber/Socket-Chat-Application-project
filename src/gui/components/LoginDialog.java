package gui.components;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.File;
import java.util.function.Consumer;

public class LoginDialog {

    public static void display(Consumer<String> onJoin) {
        Stage loginStage = new Stage();
        loginStage.initStyle(StageStyle.TRANSPARENT);

        VBox root = new VBox(20);
        root.setPadding(new Insets(30, 40, 30, 40));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: white; -fx-background-radius: 15;");

        VBox container = new VBox(root);
        container.setPadding(new Insets(20));
        container.setStyle("-fx-background-color: transparent;");
        root.setEffect(new DropShadow(15, Color.rgb(0, 0, 0, 0.2)));

        Label logo = new Label("🎨");
        logo.setStyle("-fx-background-color: #00796B; -fx-text-fill: white; -fx-padding: 15; -fx-background-radius: 12; -fx-font-size: 24px;");

        Label title = new Label("Executive Canvas");
        title.setStyle("-fx-font-weight: 900; -fx-font-size: 22px; -fx-text-fill: #1F2937;");
        Label subtitle = new Label("DIGITAL ATELIER");
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: #6B7280; -fx-font-weight: bold; -fx-letter-spacing: 2px;");

        VBox titleBox = new VBox(5, logo, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);
        VBox.setMargin(titleBox, new Insets(0, 0, 20, 0));

        TextField userField = new TextField("User" + (int) (Math.random() * 100));
        userField.setPromptText("Enter your username");
        userField.setStyle("-fx-background-color: #F3F4F6; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px; -fx-border-color: #E5E7EB; -fx-border-radius: 8;");
        userField.setPrefWidth(250);

        Button loginBtn = new Button("Join Workspace ➤");
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.getStyleClass().add("teal-button");
        loginBtn.setStyle("-fx-padding: 12; -fx-font-size: 14px;");

        Button closeBtn = new Button("✕");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #9CA3AF; -fx-font-size: 14px; -fx-cursor: hand;");
        closeBtn.setOnMouseEntered(e -> closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #EF4444; -fx-font-size: 14px; -fx-cursor: hand;"));
        closeBtn.setOnMouseExited(e -> closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #9CA3AF; -fx-font-size: 14px; -fx-cursor: hand;"));

        HBox topBox = new HBox(closeBtn);
        topBox.setAlignment(Pos.TOP_RIGHT);
        topBox.setPadding(new Insets(-20, -30, 0, 0));

        root.getChildren().addAll(topBox, titleBox, userField, loginBtn);

        closeBtn.setOnAction(e -> Platform.exit());
        loginBtn.setOnAction(e -> {
            String username = userField.getText().trim();
            if (username.isEmpty())
                username = "Anonymous";
            loginStage.close();
            onJoin.accept(username);
        });
        userField.setOnAction(loginBtn.getOnAction());

        final double[] xOffset = new double[1];
        final double[] yOffset = new double[1];
        root.setOnMousePressed(event -> {
            xOffset[0] = event.getSceneX();
            yOffset[0] = event.getSceneY();
        });
        root.setOnMouseDragged(event -> {
            loginStage.setX(event.getScreenX() - xOffset[0]);
            loginStage.setY(event.getScreenY() - yOffset[0]);
        });

        Scene scene = new Scene(container);
        scene.setFill(Color.TRANSPARENT);

        File cssFile = new File("src/gui/style.css");
        if (cssFile.exists()) {
            scene.getStylesheets().add(cssFile.toURI().toString());
        }

        loginStage.setScene(scene);
        loginStage.show();
    }
}
