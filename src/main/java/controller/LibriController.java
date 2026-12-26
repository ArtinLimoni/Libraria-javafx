package controller;

import exceptions.LibriValidationException;
import model.Libri;
import service.LibriService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class LibriController {
    private final LibriService service = new LibriService();

    @FXML
    private TextField titulliField;
    @FXML
    private TextField autoriField;
    @FXML
    private TextField vitiField;
    @FXML
    private TextField idField;
    @FXML
    private TextField cmimiField;
    @FXML
    private TextField kerkoField;
    @FXML
    private TextArea libratArea;

    @FXML
    private void handleSave() {
        try {
            service.create(new Libri(0,
                    titulliField.getText(),
                    autoriField.getText(),
                    Integer.parseInt(vitiField.getText()),
                    Double.parseDouble(cmimiField.getText())));
            titulliField.clear();
            autoriField.clear();
            vitiField.clear();
            cmimiField.clear();
            handleLoad();
        } catch (NumberFormatException e) {
            showAlert("Viti dhe cmimi duhet te jene numra.");
        } catch (LibriValidationException e) {
            showAlert(e.getMessage());
        } catch (SQLException e) {
            showAlert("Gabim ne databaze: " + e.getMessage());
        }
    }

    @FXML
    private void handleLoad() {
        try {
            libratArea.clear();
            for (Libri s : service.findAll()) {
                libratArea.appendText(s.toString() + "\n");
            }
        } catch (SQLException e) {
            showAlert("Gabim ne databaze: " + e.getMessage());
        }
    }

    @FXML
    private void handleSearch() {
        try {
            libratArea.clear();
            for (Libri s : service.search(kerkoField.getText())) {
                libratArea.appendText(s.toString() + "\n");
            }
        } catch (SQLException e) {
            showAlert("Gabim ne databaze: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        try {
            service.delete(Integer.parseInt(idField.getText()));
            idField.clear();
            handleLoad();
        } catch (NumberFormatException e) {
            showAlert("ID duhet te jete numer.");
        } catch (LibriValidationException e) {
            showAlert(e.getMessage());
        } catch (SQLException e) {
            showAlert("Gabim ne databaze: " + e.getMessage());
        }
    }

    private void showAlert(String message) {
        new Alert(Alert.AlertType.ERROR, message).showAndWait();
    }
}
