import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MyGUI extends Application {
    private BorderPane root;
    private TextField dateField;
    private TextField colorField;
    private Color randomGreen;

    @Override
    public void start(Stage applicationStage) {
        //Gridpane
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(20);
        gridPane.setVgap(20);

        Label dateLabel = new Label("Date:");
        Label colorLabel = new Label("Color:");

        dateField = new TextField();
        dateField.setPrefColumnCount(30);
        dateField.setEditable(false);

        colorField = new TextField();
        colorField.setPrefColumnCount(15);
        colorField.setEditable(false);

        double hue = 90 + new Random().nextDouble() * 60;
        randomGreen = Color.hsb(hue, 0.6, 0.85);

        gridPane.add(dateLabel, 0, 0);
        gridPane.add(dateField, 1, 0);
        gridPane.add(colorLabel, 0, 1);
        gridPane.add(colorField, 1, 1);

        // Menu items
        MenuItem dateItem = new MenuItem("Today's Date");
        MenuItem fileItem = new MenuItem("Write to File");
        MenuItem colorItem = new MenuItem("Random Color");
        MenuItem exitItem = new MenuItem("Exit");

        Menu fileMenu = new Menu("Menu");
        fileMenu.getItems().addAll(dateItem, fileItem, colorItem, exitItem);
        MenuBar menuBar = new MenuBar(fileMenu);

        // Menu actions
        dateItem.setOnAction(e -> showDate());
        fileItem.setOnAction(e -> writeFile());
        colorItem.setOnAction(e -> changeColor());
        exitItem.setOnAction(e -> applicationStage.close());

        // Window
        root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(gridPane);

        applicationStage.setScene(new Scene(root, 500, 300));
        applicationStage.setTitle("Module 3: Critical Thinking");
        applicationStage.show();
    }

    // date
    private void showDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
        dateField.setText(LocalDateTime.now().format(formatter));
    }

    // write to log
    private void writeFile() {
        if (dateField.getText().isEmpty()) {
            showAlerts(AlertType.WARNING, "Nothing to save yet!");
            return;
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter("log.txt", true))) {
            writer.println(dateField.getText());
            showAlerts(AlertType.INFORMATION, "Saved!");
        } catch (IOException ex) {
            showAlerts(AlertType.ERROR, "COULD NOT WRITE!: " + ex.getMessage());
        }
    }

    // Random green
    private void changeColor() {
        String hex = String.format("#%02X%02X%02X",
                (int) (randomGreen.getRed() * 255),
                (int) (randomGreen.getGreen() * 255),
                (int) (randomGreen.getBlue() * 255));
        colorField.setText(hex);

        root.setBackground(new Background(
                new BackgroundFill(randomGreen, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    // Alert
    private void showAlerts(AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
