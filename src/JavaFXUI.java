import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXUI extends Application {
    private Stage stage;
    private SortingApp sortingapp = new SortingApp();

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.stage.setTitle("Affaldssortering");
        sortingapp.loadTrashList();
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
        add.setOnAction(e -> {
            showCreateNewList();
        });

        Button load = new Button("Find liste");
        load.setDisable(sortingapp.getTrashli);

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

        TextField wasteInput = new TextField();
        wasteInput.setPromptText("Indtast affald");
        wasteInput.setMaxWidth(350);

        Label feedbackLabel = new Label("");
        feedbackLabel.setStyle("-fx-text-fill: red;");

        ListView<String> viewTrashList = new ListView<>();
        viewTrashList.setMaxWidth(350);
        viewTrashList.setPrefHeight(190);

        Button addWaste = new Button("Tilføj");
        addWaste.setOnAction(e -> {
            String text = wasteInput.getText().trim();
            if (text.isEmpty()) {
                feedbackLabel.setText("Din affaldslist er tom!");
            } else {
                viewTrashList.getItems().add(text);
                wasteInput.clear();
                feedbackLabel.setText("");
            }
        });

        Button removeWaste = new Button("Fjern");
        removeWaste.setOnAction(e -> {
            String selected = viewTrashList.getSelectionModel().getSelectedItem();
            if (selected == null) {
                feedbackLabel.setText("Klik på en ting i listen først!");
            } else {
                viewTrashList.getItems().remove(selected);
                feedbackLabel.setText("");
            }
        });

        Button clearList = new Button("Ryd");
        clearList.setOnAction(e -> {
            viewTrashList.getItems().clear();
            feedbackLabel.setText("");
        });

        Button backBtn = new Button("Tilbage");
        backBtn.setOnAction(e -> {
            showFindStation();
        });

        Button findContainerBtn = new Button("Find containere");
        findContainerBtn.setOnAction(e -> {
            if (viewTrashList.getItems().isEmpty()) {
                feedbackLabel.setText("Tilføj et stykke affald først!");
            } else {
                feedbackLabel.setText("");
            }
        });

        HBox buttonRow = new HBox(15, addWaste, removeWaste, clearList);
        buttonRow.setAlignment(Pos.CENTER);

        VBox centerMenu = new VBox(10, title, wasteInput, feedbackLabel, buttonRow, viewTrashList);
        centerMenu.setAlignment(Pos.CENTER);
        centerMenu.setPadding(new Insets(15));

        BorderPane bottomBar = new BorderPane();
        bottomBar.setLeft(backBtn);
        bottomBar.setRight(findContainerBtn);
        bottomBar.setPadding(new Insets(10, 15, 15, 15));

        BorderPane root = new BorderPane();
        root.setCenter(centerMenu);
        root.setBottom(bottomBar);

        Scene scene = new Scene(root, 650, 450);
        stage.setScene(scene);
    }

    private void showLoadTrashList() {

    }

    private void showAdminLogin() {

    }

    private void showTrashlist() {
        TrashList trashList = new TrashList();
    }

}