package gui.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Sidebar extends VBox {

    private ListView<String> usersListView;

    public Sidebar() {
        super(20);
        setPrefWidth(240);
        getStyleClass().add("sidebar");
        setPadding(new Insets(20));

        // App Branding
        HBox brandBox = new HBox(10);
        brandBox.setAlignment(Pos.CENTER_LEFT);
        Label logo = new Label("🎨");
        logo.setStyle("-fx-background-color: #00796B; -fx-text-fill: white; -fx-padding: 10; -fx-background-radius: 8; -fx-font-size: 18px;");

        VBox titleBox = new VBox(0);
        Label appName1 = new Label("Executive");
        appName1.setStyle("-fx-font-weight: 900; -fx-font-size: 14px; -fx-text-fill: #1F2937; line-height: 1;");
        Label appName2 = new Label("Canvas");
        appName2.setStyle("-fx-font-weight: 900; -fx-font-size: 14px; -fx-text-fill: #1F2937; line-height: 1;");
        Label appSub = new Label("DIGITAL ATELIER");
        appSub.setStyle("-fx-font-size: 10px; -fx-text-fill: #6B7280; -fx-font-weight: bold; -fx-padding: 2 0 0 0;");
        titleBox.getChildren().addAll(appName1, appName2, appSub);
        brandBox.getChildren().addAll(logo, titleBox);

        // Navigation Options
        VBox navBox = new VBox(10);
        Label navLabel = new Label("NAVIGATION");
        navLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: #6B7280; -fx-font-weight: bold;");
        navBox.getChildren().addAll(navLabel,
                createSidebarItem("💬", "Channels"),
                createSidebarItem("✉", "Direct Messages"),
                createSidebarItem("📡", "Broadcasts"),
                createSidebarItem("📁", "Files"));

        // Online Users Tracker
        VBox presenceBox = new VBox(10);
        VBox.setVgrow(presenceBox, Priority.ALWAYS);
        Label presenceLabel = new Label("PRESENCE");
        presenceLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: #6B7280; -fx-font-weight: bold;");

        usersListView = new ListView<>();
        usersListView.getStyleClass().add("user-list");
        VBox.setVgrow(usersListView, Priority.ALWAYS);
        setupUserListView();

        presenceBox.getChildren().addAll(presenceLabel, createSidebarItem("👤", "Online Users"), usersListView);

        // Action Button
        Button newMsgBtn = new Button("+ New Message");
        newMsgBtn.getStyleClass().add("teal-button");
        newMsgBtn.setMaxWidth(Double.MAX_VALUE);
        newMsgBtn.setPadding(new Insets(10));

        getChildren().addAll(brandBox, navBox, presenceBox, newMsgBtn);
    }

    public ListView<String> getUsersListView() {
        return usersListView;
    }

    private void setupUserListView() {
        usersListView.setCellFactory(listView -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    HBox hbox = new HBox(10);
                    hbox.setAlignment(Pos.CENTER_LEFT);
                    hbox.setPadding(new Insets(5));

                    Circle statusDot = new Circle(4, Color.web("#10B981"));
                    Label avatar = AvatarUtil.createAvatar(item);
                    avatar.setMinSize(28, 28);
                    avatar.setMaxSize(28, 28);
                    avatar.setStyle("-fx-font-size: 11px; -fx-background-radius: 14;");

                    Label nameLabel = new Label(item);
                    nameLabel.setStyle("-fx-text-fill: #374151; -fx-font-weight: bold;");

                    hbox.getChildren().addAll(statusDot, avatar, nameLabel);
                    setGraphic(hbox);
                }
            }
        });
    }

    private HBox createSidebarItem(String icon, String text) {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);
        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-text-fill: #4B5563; -fx-font-size: 14px;");
        Label textLabel = new Label(text);
        textLabel.setStyle("-fx-text-fill: #374151; -fx-font-weight: bold; -fx-font-size: 12px;");
        box.getChildren().addAll(iconLabel, textLabel);
        return box;
    }
}
