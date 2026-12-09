import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXUI extends Application {
    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.stage.setTitle("Affaldssortering");

        startScreen();

        this.stage.show();
    }

    private void startScreen() {
        Label title = new Label("Velkommen til Affaldssortering");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button findStationBtn = new Button("Find genbrugsplads");
        findStationBtn.setPrefWidth(200);

        Button exitBtn = new Button("Afslut");
        exitBtn.setPrefWidth(200);

        findStationBtn.setOnAction(e -> {
            showFindStation();
        });

        exitBtn.setOnAction(e -> {
            Platform.exit();
        });

        VBox layout = new VBox(15, title, findStationBtn, exitBtn);
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 650, 450);
        stage.setScene(scene);
    }

    private void showFindStation() {
        Label title = new Label("Find genbrugsplads");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button add = new Button("Ny liste");
        add.setOnAction(e->{
            showCreateNewList();
        });

        Button load = new Button("Find liste");

        Button admin = new Button("Admin");

        Button backBtn = new Button("Tilbage");
        backBtn.setOnAction(e -> {
            startScreen();
        });

        VBox centerMenu = new VBox(15, title, add, load, backBtn);
        centerMenu.setAlignment(Pos.CENTER);

        HBox topBar = new HBox(15, admin);
        topBar.setAlignment(Pos.TOP_RIGHT);
        topBar.setPadding(new Insets(10));


        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(centerMenu);

        Scene scene = new Scene(root, 650, 550);
        stage.setScene(scene);
    }

    private void showCreateNewList() {
        Label title = new Label("Tilføj affald");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button addWaste = new Button ("Tilføj");
        Button clearList = new Button ("Ryd");

        Button removeWaste = new Button ("Fjern");
        removeWaste.setOnAction();


        Button backBtn = new Button("Tilbage");
        backBtn.setOnAction(e -> {
            showFindStation();
        });

        HBox Centermenu = new HBox(15, addWaste, removeWaste, clearList);
        Centermenu.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setCenter(Centermenu);

        Scene scene = new Scene(root, 650, 450);
        stage.setScene(scene);
    }

    private void showLoadTrashList() {

    }

    private void showAdminLogin() {

    }
    private void showTrashlist(){
        TrashList trashList = new TrashList();
    }

}