package gui.components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MessageBubble {
    public static VBox create(String name, String time, String message, String styleClass, Pos alignment, Pos headerAlignment) {
        VBox messageVBox = new VBox(5);
        messageVBox.setAlignment(alignment);

        HBox header = new HBox(10);
        header.setAlignment(headerAlignment);
        Label timeLabel = new Label(time);
        timeLabel.setStyle("-fx-text-fill: #9CA3AF; -fx-font-size: 10px;");
        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-text-fill: #374151; -fx-font-weight: bold; -fx-font-size: 12px;");
        
        if (headerAlignment == Pos.CENTER_RIGHT) {
            header.getChildren().addAll(timeLabel, nameLabel); // Time before Name for right side
        } else {
            header.getChildren().addAll(nameLabel, timeLabel); // Name before Time for left side
        }

        Label content = new Label(message);
        content.setWrapText(true);
        content.setMaxWidth(400);
        content.getStyleClass().add(styleClass);
        
        messageVBox.getChildren().addAll(header, content);
        return messageVBox;
    }
}
