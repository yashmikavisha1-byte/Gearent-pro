package controller;

import dao.EquipmentDAO;
import entity.Equipment;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryController {

    @FXML private TableView<Equipment> tblInventory;
    @FXML private TableColumn<Equipment, Integer> colId;
    @FXML private TableColumn<Equipment, String> colCategory, colBrand, colModel, colStatus;
    @FXML private TableColumn<Equipment, Double> colPrice;
    @FXML private TextField txtSearch;

    private final EquipmentDAO equipmentDAO = new EquipmentDAO();
    private ObservableList<Equipment> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("equipmentId"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("basePrice"));

        // FIXED PROPERTY: Matches getStatusName() in the Entity
        colStatus.setCellValueFactory(new PropertyValueFactory<>("statusName"));

        colCategory.setCellValueFactory(cellData -> {
            if (cellData.getValue().getCategory() != null) {
                return new SimpleStringProperty(cellData.getValue().getCategory().getName());
            }
            return new SimpleStringProperty("N/A");
        });

        loadInventory();

        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            handleSearch(newValue);
        });
    }

    private void loadInventory() {
        try {
            List<Equipment> items = equipmentDAO.getAllEquipment();
            masterData = FXCollections.observableArrayList(items);
            tblInventory.setItems(masterData);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Failed to load inventory: " + e.getMessage());
            alert.show();
            e.printStackTrace();
        }
    }

    private void handleSearch(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            tblInventory.setItems(masterData);
            return;
        }
        List<Equipment> filteredList = masterData.stream()
                .filter(e -> e.getBrand().toLowerCase().contains(searchText.toLowerCase()) ||
                        e.getModel().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
        tblInventory.setItems(FXCollections.observableArrayList(filteredList));
    }

    @FXML
    void btnAddEquipmentOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION, "Opening Add Equipment Form...").show();
    }

    @FXML
    void btnFilterOnAction(ActionEvent event) {
        handleSearch(txtSearch.getText());
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        if (txtSearch != null) {
            txtSearch.clear();
        }
        tblInventory.setItems(masterData);
    }
}