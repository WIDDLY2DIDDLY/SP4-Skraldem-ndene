import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class JavaFXUI extends Application {
    private Stage stage;

    private SortingApp sortingApp = new SortingApp();

    private Map<Category, Button> containerButtons = new HashMap<>();
    private TrashList activeTrashList;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.stage.setTitle("Affaldssortering");
        sortingApp.loadTrashList();
        sortingApp.loadStations();
        startScreen();

        this.stage.show();
    }

    private void startScreen() {
        Label title = new Label("Velkommen til Affaldssortering");
        title.setStyle("-fx-font-family: sans-serif; -fx-font-size: 20px; -fx-font-weight: bold;");

        Button findStationBtn = new Button("Find Genbrugsplads");
        findStationBtn.setPrefWidth(200);
        findStationBtn.setOnAction(e -> {
            showFindStation();
        });
        Button exitBtn = new Button("Afslut");
        exitBtn.setPrefWidth(200);
        exitBtn.setOnAction(e -> {
            Platform.exit();
        });

        VBox layout = new VBox(15, title, findStationBtn, exitBtn);
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 650, 450);
        stage.setScene(scene);
    }

    private void showFindStation() {
        Label title = new Label("Find Genbrugsplads");
        title.setStyle("-fx-font-family: sans-serif; -fx-font-size: 18px; -fx-font-weight: bold;");

        Button add = new Button("Ny Liste");
        add.setOnAction(e -> {
            sortingApp.newTrashList();
            showCreateNewList();
        });

        Button load = new Button("Find Liste");
        load.setDisable(sortingApp.getTrashLists().isEmpty());
        load.setOnAction(e -> {
            showLoadTrashList();
        });
        Button showStation = new Button("Vis genbrugsplads");
        showStation.setOnAction(e -> {
            activeTrashList = sortingApp.getTrashList();
            sortingApp.sortTrashList();
            sortingApp.saveTrashList();
            demoRecyclingStation();
        });

        Button admin = new Button("Admin");
        admin.setOnAction(e -> {
            showAdminLogin();
        });

        Button backBtn = new Button("Tilbage");
        backBtn.setOnAction(e -> {
            startScreen();
        });

        VBox centerMenu = new VBox(15, title, add, load, showStation, backBtn);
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
        Label title = new Label("Tilføj Affald");
        title.setStyle("-fx-font-family: sans-serif; -fx-font-size: 18px; -fx-font-weight: bold;");

        TextField wasteInput = new TextField();
        wasteInput.setPromptText("Indtast affald");
        wasteInput.setMaxWidth(350);

        Label feedbackLabel = new Label("");
        feedbackLabel.setStyle("-fx-text-fill: red;");

        ListView<String> viewTrashList = new ListView<>();
        viewTrashList.setMaxWidth(350);
        viewTrashList.setPrefHeight(190);

        for (Waste w : sortingApp.getTrashList().getWasteList()) {
            viewTrashList.getItems().add(w.getWaste());
        }
        Button addWaste = new Button("Tilføj");
        addWaste.setOnAction(e -> {
            String text = wasteInput.getText().trim();
            if (text.isEmpty()) {
                feedbackLabel.setText("Skriv noget affald først!");
            } else if (text.contains(";")) {
                feedbackLabel.setText("Affald må ikke indeholde ;");
            } else {
                sortingApp.getTrashList().addWaste(text, null);
                sortingApp.saveTrashList();
                viewTrashList.getItems().add(text);
                wasteInput.clear();
                feedbackLabel.setText("");
            }
        });

        Button removeWaste = new Button("Fjern");
        removeWaste.setOnAction(e -> {
            String selected = viewTrashList.getSelectionModel().getSelectedItem();
            if (selected == null) {
                feedbackLabel.setText("Vælg affald først!");
            } else {
                sortingApp.getTrashList().removeWaste(selected);
                sortingApp.saveTrashList();
                viewTrashList.getItems().remove(selected);
                feedbackLabel.setText("");
            }
        });

        Button clearList = new Button("Ryd");
        clearList.setOnAction(e -> {
            sortingApp.getTrashList().clearList();
            sortingApp.saveTrashList();
            viewTrashList.getItems().clear();
            feedbackLabel.setText("");
        });

        Button backBtn = new Button("Tilbage");
        backBtn.setOnAction(e -> {
            sortingApp.removeEmptyTrashLists();
            sortingApp.saveTrashList();
            showFindStation();
        });

        Button findContainerBtn = new Button("Find containere");
        findContainerBtn.setOnAction(e -> {
            if (viewTrashList.getItems().isEmpty()) {
                feedbackLabel.setText("Tilføj et stykke affald først!");
            } else {
                feedbackLabel.setText("");
                sortingApp.sortTrashList();
                sortingApp.saveTrashList();
                activeTrashList = sortingApp.getTrashList();
                demoRecyclingStation();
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
        Stage popup = new Stage();
        popup.initOwner(stage);
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Find Liste");

        Label title = new Label("Vælg Liste");
        title.setStyle("-fx-font-family: sans-serif; -fx-font-size: 16px; -fx-font-weight: bold;");

        ListView<String> savedLists = new ListView<>();
        savedLists.setPrefHeight(180);

        for (int i = 0; i < sortingApp.getTrashLists().size(); i++) {
            int antalTing = sortingApp.getTrashLists().get(i).getWasteList().size();
            savedLists.getItems().add("Affaldsliste " + (i + 1) + " (" + antalTing + " ting)");
        }

        Label feedbackLabel = new Label("");
        feedbackLabel.setStyle("-fx-text-fill: red;");

        Button openBtn = new Button("Vælg");
        openBtn.setOnAction(e -> {
            int selectedIndex = savedLists.getSelectionModel().getSelectedIndex();
            if (selectedIndex == -1) {
                feedbackLabel.setText("Vælg en liste først!");
            } else {
                feedbackLabel.setText("");
                sortingApp.selectTrashList(selectedIndex);
                popup.close();
                showCreateNewList();
            }
        });

        Button cancelBtn = new Button("Annuller");
        cancelBtn.setOnAction(e -> {
            popup.close();
        });

        VBox centerBox = new VBox(10, title, savedLists, feedbackLabel);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(15));

        BorderPane bottomBar = new BorderPane();
        bottomBar.setLeft(cancelBtn);
        bottomBar.setRight(openBtn);
        bottomBar.setPadding(new Insets(0, 15, 15, 15));

        BorderPane root = new BorderPane();
        root.setCenter(centerBox);
        root.setBottom(bottomBar);

        Scene popupScene = new Scene(root, 350, 320);
        popup.setScene(popupScene);
        popup.showAndWait();
    }

    private void showAdminLogin() {
        Stage popup = new Stage();
        popup.initOwner(stage);
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Admin Login");

        Label title = new Label("Log ind");
        title.setStyle("-fx-font-family: sans-serif; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label feedbackLabel = new Label("");
        feedbackLabel.setStyle("-fx-text-fill: red;");

        TextField usernameInput = new TextField();
        usernameInput.setPromptText("Brugernavn");
        usernameInput.setStyle("-fx-font-size: 12px;");
        usernameInput.setMaxWidth(150);

        PasswordField passwordInput = new PasswordField();
        passwordInput.setPromptText("Adgangskode");
        passwordInput.setStyle("-fx-font-size: 12px;");
        passwordInput.setMaxWidth(150);

        Button loginBtn = new Button("Log ind");
        loginBtn.setOnAction(e -> {
            String username = usernameInput.getText().trim();
            String password = passwordInput.getText().trim();
            if (username.isEmpty() || password.isEmpty()) {
                feedbackLabel.setText("Udfyld både brugernavn og adgangskode!");
            } else if (sortingApp.adminLogin(username, password)) {
                feedbackLabel.setText("");
                System.out.println("Admin logget ind");
                popup.close();
                showAdminScreen();
            } else {
                feedbackLabel.setText("Forkert brugernavn eller adgangskode!");
                passwordInput.clear();
            }
        });
        Button cancelBtn = new Button("Annuller");
        cancelBtn.setOnAction(e -> {
            popup.close();
        });

        VBox centerBox = new VBox(10, title, usernameInput, passwordInput, feedbackLabel);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(15));

        BorderPane bottomBar = new BorderPane();
        bottomBar.setLeft(cancelBtn);
        bottomBar.setRight(loginBtn);
        bottomBar.setPadding(new Insets(0, 15, 15, 15));

        BorderPane root = new BorderPane();
        root.setCenter(centerBox);
        root.setBottom(bottomBar);

        Scene adminScene = new Scene(root, 300, 210);
        popup.setScene(adminScene);
        popup.showAndWait();

    }

    private void showAdminScreen() {
        RecyclingStation station = sortingApp.getCurrentStation();
        Label title = new Label("Panel –  " + "" + station.getName());
        title.setStyle("-fx-font-family: sans-serif; -fx-font-size: 18px; -fx-font-weight: bold;");

        ComboBox<Category> categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll(Category.values());
        categoryBox.getItems().removeAll(
                Category.VI_MODTAGER_IKKE,
                Category.SPØRG_PERSONALET_PÅ_GENBRUGSPLADSEN);
        categoryBox.setPromptText("Vælg kategori");
        categoryBox.setMaxWidth(350);

        Label feedbackLabel = new Label("");
        feedbackLabel.setStyle("-fx-text-fill: red;");

        ListView<String> viewContainers = new ListView<>();
        viewContainers.setMaxWidth(350);
        viewContainers.setPrefHeight(190);

        if (station != null) {
            for (Container c : station.getContainers()) {
                viewContainers.getItems().add(c.getCategory().toString());
            }
        }

        Button addContainer = new Button("Tilføj");
        addContainer.setOnAction(e -> {
            Category chosen = categoryBox.getValue();
            if (chosen == null) {
                feedbackLabel.setText("Vælg en kategori først!");
            } else if (station != null) {
                station.addContainer(chosen);
                viewContainers.getItems().add(chosen.toString());
                categoryBox.setValue(null);
                feedbackLabel.setText("");
            }
        });

        Button removeContainer = new Button("Fjern");
        removeContainer.setOnAction(e -> {
            int selectedIndex = viewContainers.getSelectionModel().getSelectedIndex();
            if (selectedIndex == -1) {
                feedbackLabel.setText("Vælg en container først!");
            } else if (station != null) {
                Container toRemove = station.getContainers().get(selectedIndex);
                station.removeContainer(toRemove);
                viewContainers.getItems().remove(selectedIndex);
                feedbackLabel.setText("");
            }
        });
        Button logoutBtn = new Button("Log ud");
        logoutBtn.setOnAction(e -> {
            sortingApp.adminLogout();
            showFindStation();
        });

        HBox buttonRow = new HBox(15, addContainer, removeContainer);
        buttonRow.setAlignment(Pos.CENTER);

        VBox centerMenu = new VBox(10, title, categoryBox, feedbackLabel, buttonRow, viewContainers);
        centerMenu.setAlignment(Pos.CENTER);
        centerMenu.setPadding(new Insets(15));

        BorderPane topBar = new BorderPane();
        topBar.setLeft(logoutBtn);
        topBar.setPadding(new Insets(10, 15, 15, 15));

        BorderPane root = new BorderPane();
        root.setCenter(centerMenu);
        root.setTop(topBar);

        Scene scene = new Scene(root, 650, 450);
        stage.setScene(scene);
    }

    private void demoRecyclingStation() {
        Label title = new Label("Genbrugspladsen");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label description = new Label("Her kan du se, hvilke containere du skal bruge.");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(20));

        containerButtons.clear();

        int column = 0;
        int row = 0;

        RecyclingStation station = sortingApp.getCurrentStation();

        if (station != null) {
            for (Container c : station.getContainers()) {
                Category category = c.getCategory();
                Button container = new Button("#" + c.getNumber() + "\n" + category.toString().replace("_", " "));
                container.setPrefSize(180, 75);
                container.setStyle(
                        "-fx-background-color: #777777;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-weight: bold;"
                );

                containerButtons.put(category, container);
                grid.add(container, column, row);

                column++;
                if (column == 4) {
                    column = 0;
                    row++;
                }
            }
        }

        Label wasteTitle = new Label("Dit affald og hvor det skal hen");
        wasteTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        ListView<String> wasteOverview = new ListView<>();
        wasteOverview.setPrefWidth(300);
        wasteOverview.setPrefHeight(450);

        if (activeTrashList != null) {
            for (Waste waste : activeTrashList.getWasteList()) {
                String categoryName;

                if (waste.getCategory() == null) {
                    categoryName = "Afventer sortering";
                } else {
                    categoryName = waste.getCategory().toString().replace("_", " ");
                }

                wasteOverview.getItems().add(
                        waste.getWaste() + " → " + categoryName
                );
            }
        }

        VBox rightPanel = new VBox(10, wasteTitle, wasteOverview);
        rightPanel.setPadding(new Insets(20));
        rightPanel.setPrefWidth(330);

        Button backBtn = new Button("Tilbage");
        backBtn.setOnAction(e -> showFindStation());

        BorderPane layout = new BorderPane();

        VBox centerContent = new VBox(15, title, description, grid, backBtn);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(20));

        layout.setCenter(centerContent);
        layout.setRight(rightPanel);

        Scene scene = new Scene(layout, 1250, 750);
        stage.setScene(scene);

        updateContainerHighlights(activeTrashList);
    }

    private void updateContainerHighlights(TrashList trashList) {
        Set<Category> categoriesWithWaste = new HashSet<>();

        if (trashList != null && trashList.getWasteList() != null) {
            for (Waste waste : trashList.getWasteList()) {
                if (waste != null && waste.getCategory() != null) {
                    categoriesWithWaste.add(waste.getCategory());
                }
            }
        }

        for (Category category : containerButtons.keySet()) {
            Button container = containerButtons.get(category);

            if (categoriesWithWaste.contains(category)) {
                String color = getCategoryColor(category);

                container.setStyle("-fx-background-color: " + color + ";" + "-fx-text-fill: white;" + "-fx-font-weight: bold;" + "-fx-background-radius: 10;");

                DropShadow glow = new DropShadow();
                glow.setColor(Color.web(color));
                glow.setRadius(25);
                glow.setSpread(0.5);

                container.setEffect(glow);

            } else {
                container.setStyle("-fx-background-color: #777777;" + "-fx-text-fill: white;" + "-fx-background-radius: 10;");
                container.setEffect(null);
            }
        }

    }

    private String getCategoryColor(Category category) {
        int hue = (category.ordinal() * 37) % 360;
        javafx.scene.paint.Color color = javafx.scene.paint.Color.hsb(hue, 0.8, 0.9);

        return String.format("#%02X%02X%02X", (int) (color.getRed() * 255), (int) (color.getGreen() * 255), (int) (color.getBlue() * 255));
    }
}
