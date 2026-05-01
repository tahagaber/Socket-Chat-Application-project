package gui.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class ChatArea extends BorderPane {

    private VBox chatBox;
    private ScrollPane chatScrollPane;
    private TextField inputField;
    private Label activeMembersLabel;

    public ChatArea(Runnable onSendAction) {
        getStyleClass().add("main-chat");

        // 1. Header Bar
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(15, 20, 15, 20));
        header.getStyleClass().add("header-bar");

        HBox chatInfo = new HBox(10);
        chatInfo.setAlignment(Pos.CENTER_LEFT);
        HBox groupedAvatars = new HBox(-10);
        groupedAvatars.getChildren().addAll(new Circle(15, Color.web("#1F2937")), new Circle(15, Color.web("#4B5563")));

        VBox chatTitleBox = new VBox(2);
        Label chatTitle = new Label("Group Chat / Broadcast");
        chatTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        activeMembersLabel = new Label("1 Active Members");
        activeMembersLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #6B7280;");
        chatTitleBox.getChildren().addAll(chatTitle, activeMembersLabel);
        chatInfo.getChildren().addAll(groupedAvatars, chatTitleBox);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox rightIcons = new HBox(15, new Label("🔍"), new Label("📞"), new Label("🎥"), new Label("⋮"));
        rightIcons.setAlignment(Pos.CENTER);
        rightIcons.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 16px;");

        header.getChildren().addAll(chatInfo, spacer, rightIcons);
        setTop(header);

        // 2. Chat Box (Center)
        chatBox = new VBox(15);
        chatBox.setPadding(new Insets(20));
        chatBox.setStyle("-fx-background-color: #FAFAFA;");

        chatScrollPane = new ScrollPane(chatBox);
        chatScrollPane.setFitToWidth(true);
        chatScrollPane.getStyleClass().add("chat-scroll-pane");
        chatScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        chatBox.heightProperty().addListener((observable, oldValue, newValue) -> chatScrollPane.setVvalue(1.0)); // Auto-scroll

        setCenter(chatScrollPane);

        // 3. Input Area (Bottom)
        VBox bottomWrapper = new VBox();
        bottomWrapper.getStyleClass().add("input-area");
        bottomWrapper.setPadding(new Insets(15, 20, 15, 20));

        HBox inputContainer = new HBox(10);
        inputContainer.getStyleClass().add("input-field-container");
        inputContainer.setAlignment(Pos.CENTER);
        inputContainer.setPadding(new Insets(5, 5, 5, 15));

        Label attachIcon = new Label("➕");
        Label emojiIcon = new Label("☺");
        attachIcon.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 14px; -fx-cursor: hand;");
        emojiIcon.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 14px; -fx-cursor: hand;");

        inputField = new TextField();
        inputField.setPromptText("Type your message...");
        inputField.getStyleClass().add("input-field");
        HBox.setHgrow(inputField, Priority.ALWAYS);

        Button sendBtn = new Button("Send ➤");
        sendBtn.getStyleClass().add("teal-button");
        sendBtn.setPadding(new Insets(8, 20, 8, 20));

        inputContainer.getChildren().addAll(attachIcon, emojiIcon, inputField, sendBtn);

        Label desc = new Label("ENTER TO SEND    SHIFT + ENTER FOR NEW LINE");
        desc.setStyle("-fx-font-size: 9px; -fx-text-fill: #9CA3AF; -fx-padding: 10 0 0 0;");

        bottomWrapper.getChildren().addAll(inputContainer, desc);
        bottomWrapper.setAlignment(Pos.CENTER);
        setBottom(bottomWrapper);

        // Action Handlers
        sendBtn.setOnAction(e -> onSendAction.run());
        inputField.setOnAction(e -> onSendAction.run());
    }

    public void setActiveMembersCount(int count) {
        activeMembersLabel.setText(count + " Active Members");
    }

    public String getInputText() {
        return inputField.getText();
    }

    public void clearInputText() {
        inputField.clear();
    }

    public void addMyMessage(String time, String message) {
        HBox container = new HBox(10);
        container.setAlignment(Pos.TOP_RIGHT);
        container.setPadding(new Insets(5, 5, 5, 50));

        VBox messageVBox = MessageBubble.create("You", time, message, "message-bubble-me", Pos.TOP_RIGHT, Pos.CENTER_RIGHT);
        container.getChildren().addAll(messageVBox, AvatarUtil.createAvatar("You"));
        chatBox.getChildren().add(container);
    }

    public void addOtherMessage(String sender, String time, String message) {
        HBox container = new HBox(10);
        container.setAlignment(Pos.TOP_LEFT);
        container.setPadding(new Insets(5, 50, 5, 5));

        VBox messageVBox = MessageBubble.create(sender, time, message, "message-bubble-other", Pos.TOP_LEFT, Pos.CENTER_LEFT);
        container.getChildren().addAll(AvatarUtil.createAvatar(sender), messageVBox);
        chatBox.getChildren().add(container);
    }

    public void addServerMessage(String message) {
        HBox container = new HBox();
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(10, 0, 10, 0));

        Label content = new Label(message);
        content.getStyleClass().add("message-bubble-server");

        container.getChildren().add(content);
        chatBox.getChildren().add(container);
    }
}
