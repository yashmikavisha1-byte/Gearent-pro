package controller;

import dao.CustomerDAO;
import entity.Customer;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerController {

    @FXML private TableView<Customer> tblCustomers;
    @FXML private TableColumn<Customer, Integer> colId;
    @FXML private TableColumn<Customer, String> colName, colNic, colContact, colLevel;
    @FXML private TextField txtSearch;

    private final CustomerDAO customerDAO = new CustomerDAO();
    private ObservableList<Customer> allCustomers = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // FIXED: Mapping to match Customer.java field names exactly
        colId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));

        // This looks for getNicPassport() in Customer.java
        colNic.setCellValueFactory(new PropertyValueFactory<>("nicPassport"));

        // This looks for getContact() in Customer.java
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));

        // Using a Lambda for the Enum type to avoid PropertyValueFactory issues
        colLevel.setCellValueFactory(cellData -> {
            if (cellData.getValue() != null && cellData.getValue().getMembershipType() != null) {
                return new SimpleStringProperty(cellData.getValue().getMembershipType().name());
            }
            return new SimpleStringProperty("REGULAR");
        });

        loadCustomers();

        // Listen for real-time typing in the search bar
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filterCustomers(newValue);
        });
    }

    private void loadCustomers() {
        try {
            List<Customer> list = customerDAO.getAllCustomers();
            if (list != null) {
                allCustomers = FXCollections.observableArrayList(list);
                tblCustomers.setItems(allCustomers);
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load customers: " + e.getMessage()).show();
        }
    }

    private void filterCustomers(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            tblCustomers.setItems(allCustomers);
            return;
        }

        String lowerCaseFilter = searchText.toLowerCase();
        List<Customer> filtered = allCustomers.stream()
                .filter(c ->
                        (c.getName() != null && c.getName().toLowerCase().contains(lowerCaseFilter)) ||
                                (c.getNicPassport() != null && c.getNicPassport().toLowerCase().contains(lowerCaseFilter)) ||
                                (c.getContact() != null && c.getContact().contains(searchText))
                )
                .collect(Collectors.toList());

        tblCustomers.setItems(FXCollections.observableArrayList(filtered));
    }

    @FXML
    void btnAddCustomerOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION, "Opening Customer Registration Form...").show();
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        filterCustomers(txtSearch.getText());
    }
}