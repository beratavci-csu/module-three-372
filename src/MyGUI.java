import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MyGUI extends Application {
    private Label dateLabel;
    private TextField dateField;


    @Override
    public void start(Stage applicationStage) {

        GridPane gridPane = null;
        gridPane = new GridPane();

        gridPane.setPadding(new Insets(10, 10, 10, 10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);


        dateLabel = new Label("Date:");

        dateField = new TextField();
        dateField.setPrefColumnCount(30);
        dateField.setEditable(false);


        gridPane.add(dateLabel, 0, 0);
        gridPane.add(dateField, 1, 0);



        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("Menu");
        MenuItem dateItem = new MenuItem("Today's Date");
        MenuItem fileItem = new MenuItem("Write to File");
        MenuItem exitItem = new MenuItem("Exit");
        MenuItem colorItem = new MenuItem("Random Color");







        fileMenu.getItems().add(dateItem);
        fileMenu.getItems().add(fileItem);
        fileMenu.getItems().add(colorItem);
        fileMenu.getItems().add(exitItem);
        menuBar.getMenus().add(fileMenu);




        VBox topContainer = new VBox(menuBar, gridPane);


        BorderPane root = new BorderPane();
        root.setTop(topContainer);
        //root.setCenter(new Label("Main Content Area"));
        Scene scene = new Scene(root, 600, 600);

        //actions
        exitItem.setOnAction(e -> applicationStage.close());

        dateItem.setOnAction(e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
            dateField.setText(now.format(formatter));
        });

        colorItem.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                Random rand = new Random();
                double hue = 90 + rand.nextDouble() * 60;
                Color randomGreen = Color.hsb(hue, 0.6, 0.85);

                root.setBackground(new Background(
                        new BackgroundFill(randomGreen, CornerRadii.EMPTY, Insets.EMPTY)));
            }
        });


        applicationStage.setScene(scene);
        applicationStage.setTitle("Module 3: Critical Thinking"); // Set window's title
        applicationStage.show();
    }
    public static void main(String [] args) {
        launch(args); // Launch application
    }
}
