package ui;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;

import domain.Repo;
import domain.User;
import service.ApiException;
import service.GitHubApi;

public class MainController {

    private final GitHubApi gitHubService = new GitHubApi();

    @FXML private TextField usernameField;
    @FXML private Button searchButton;
    @FXML private Label statusLabel;
    @FXML private ProgressIndicator loadingIndicator;
    @FXML private ImageView avatarImageView;
    @FXML private Label nameLabel;
    @FXML private Label bioLabel;
    @FXML private Label followersLabel;
    @FXML private Label locationLabel;
    @FXML private Label creationDateLabel;
    @FXML private TableView<Repo> reposTable;
    @FXML private TableColumn<Repo, String> nameCol;
    @FXML private TableColumn<Repo, String> langCol;
    @FXML private TableColumn<Repo, Integer> starsCol;
    @FXML private TableColumn<Repo, String> updatedCol;
    @FXML private PieChart languageChart;

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(cellData ->
            new ReadOnlyStringWrapper(cellData.getValue().getName()));

        langCol.setCellValueFactory(cellData ->
            new ReadOnlyStringWrapper(cellData.getValue().getLanguage() != null
                ? cellData.getValue().getLanguage()
                : "N/A"));

        starsCol.setCellValueFactory(cellData ->
            new ReadOnlyObjectWrapper<>(cellData.getValue().getStargazersCount()));

        updatedCol.setCellValueFactory(cellData ->
            new ReadOnlyStringWrapper(
                cellData.getValue().getUpdatedAt()
                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"))
            ));

        loadingIndicator.setVisible(false);
    }

    @FXML
    private void handleSearch() {
        String username = usernameField.getText().trim();

        if (username.isEmpty()) {
            setStatus("Ingrese un nombre de usuario.", "red");
            return;
        }

        searchButton.setDisable(true);
        loadingIndicator.setVisible(true);
        setStatus("Buscando " + username + "...", "blue");

        new Thread(() -> {
            try {
                User user = gitHubService.fetchUser(username).orElse(null);
                if (user == null) {
                    Platform.runLater(() ->
                        setStatus("Usuario '" + username + "' no encontrado, error de capa 8.", "red"));
                    return;
                }

                List<Repo> repos = gitHubService.fetchRepos(username);

                Platform.runLater(() -> {
                    updateProfileUI(user);
                    updateReposTable(repos);
                    updateLanguageChart(repos);
                    setStatus("Búsqueda completa para " + username + ".", "green");
                });

            } catch (ApiException e) {
                Platform.runLater(() ->
                    setStatus("Error de API (" + e.getStatusCode() + "): " + e.getMessage(), "red"));

            } catch (IOException | InterruptedException e) {
                Platform.runLater(() ->
                    setStatus("Error de red o JSON: " + e.getMessage(), "red"));

            } finally {
                // Habilitar UI
                Platform.runLater(() -> {
                    searchButton.setDisable(false);
                    loadingIndicator.setVisible(false);
                });
            }
        }).start();
    }

    private void updateProfileUI(User user) {
        nameLabel.setText(user.getName() != null ? user.getName() : user.getLogin());
        bioLabel.setText(user.getBio() != null ? user.getBio() : "Sin biografía.");
        followersLabel.setText("Seguidores: " + user.getFollowersCount()
            + " | Seguidos: " + user.getFollowingCount());
        locationLabel.setText("Ubicación: " + (user.getLocation() != null
            ? user.getLocation() : "N/A"));
        creationDateLabel.setText("Creado el: "
            + user.getCreatedAt().format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy")));

        if (user.getAvatarUrl() != null) {
            Image avatar = new Image(user.getAvatarUrl(), true);
            avatarImageView.setImage(avatar);
        } else {
            avatarImageView.setImage(null);
        }
    }

    private void updateReposTable(List<Repo> repos) {
        reposTable.setItems(FXCollections.observableArrayList(repos));
    }

    private void updateLanguageChart(List<Repo> repos) {
        Map<String, Long> languageCounts = repos.stream()
            .filter(repo -> repo.getLanguage() != null)
            .collect(Collectors.groupingBy(Repo::getLanguage, Collectors.counting()));

        List<PieChart.Data> pieChartData = languageCounts.entrySet().stream()
            .map(entry -> new PieChart.Data(
                entry.getKey() + " (" + entry.getValue() + ")", entry.getValue()))
            .collect(Collectors.toList());

        languageChart.setData(FXCollections.observableArrayList(pieChartData));
        languageChart.setTitle("Lenguajes Principales de Repositorios");
    }

    private void setStatus(String message, String color) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: " + color + ";");
    }
}
