package com.inventory.controller;

import com.inventory.dao.CategoryDAO;
import com.inventory.dao.ProductDAO;
import com.inventory.dao.SupplierDAO;
import com.inventory.model.Category;
import com.inventory.model.Product;
import com.inventory.model.Supplier;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class InventoryController {
    @FXML
    private TextField idField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField quantityField;

    @FXML
    private TextField thresholdField;

    @FXML
    private CheckBox alertEnabledCheckBox;

    @FXML
    private ComboBox<Category> categoryComboBox;

    @FXML
    private ComboBox<Supplier> supplierComboBox;

    @FXML
    private TextField searchField;

    @FXML
    private Button backButton;

    @FXML
    private TableView<Product> productTable;

    @FXML
    private TableColumn<Product, String> idColumn;

    @FXML
    private TableColumn<Product, String> nameColumn;

    @FXML
    private TableColumn<Product, Double> priceColumn;

    @FXML
    private TableColumn<Product, Integer> quantityColumn;

    @FXML
    private TableColumn<Product, Integer> thresholdColumn;

    @FXML
    private TableColumn<Product, String> statusColumn;

    @FXML
    private Label messageLabel;

    @FXML
    private Label lowStockCountLabel;

    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;
    private SupplierDAO supplierDAO;
    private int currentUserId;
    private ObservableList<Product> allProducts;

    @FXML
    public void initialize() {
        productDAO = new ProductDAO();
        categoryDAO = new CategoryDAO();
        supplierDAO = new SupplierDAO();
        setupTable();
        loadCategoriesAndSuppliers();
    }

    private void loadCategoriesAndSuppliers() {
        if (categoryComboBox != null) {
            try {
                // Set cell factory to display category name
                categoryComboBox.setCellFactory(param -> new ListCell<Category>() {
                    @Override
                    protected void updateItem(Category item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item.getName());
                        }
                    }
                });
                
                // Set button cell for display
                categoryComboBox.setButtonCell(new ListCell<Category>() {
                    @Override
                    protected void updateItem(Category item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item.getName());
                        }
                    }
                });
                
                List<Category> categories = categoryDAO.getAllCategories();
                categoryComboBox.setItems(FXCollections.observableArrayList(categories));
                categoryComboBox.setPromptText("Select Category");
            } catch (Exception e) {
                System.err.println("Error loading categories: " + e.getMessage());
                e.printStackTrace();
            }
        }

        if (supplierComboBox != null) {
            try {
                // Set cell factory to display supplier name
                supplierComboBox.setCellFactory(param -> new ListCell<Supplier>() {
                    @Override
                    protected void updateItem(Supplier item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item.getName());
                        }
                    }
                });
                
                // Set button cell for display
                supplierComboBox.setButtonCell(new ListCell<Supplier>() {
                    @Override
                    protected void updateItem(Supplier item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item.getName());
                        }
                    }
                });
                
                List<Supplier> suppliers = supplierDAO.getAllSuppliers();
                supplierComboBox.setItems(FXCollections.observableArrayList(suppliers));
                supplierComboBox.setPromptText("Select Supplier");
            } catch (Exception e) {
                System.err.println("Error loading suppliers: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public void setCurrentUserId(int userId) {
        this.currentUserId = userId;
        refreshTable();
        updateLowStockCount();
        // Check and show alerts for existing low stock items
        checkAndShowLowStockAlerts();
    }

    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        thresholdColumn.setCellValueFactory(new PropertyValueFactory<>("lowStockThreshold"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("stockStatus"));

        // Add row styling for low stock items
        productTable.setRowFactory(tv -> new TableRow<Product>() {
            @Override
            protected void updateItem(Product item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else {
                    if (item.isCriticalStock()) {
                        setStyle("-fx-background-color: #ffebee; -fx-text-fill: #c62828; -fx-font-weight: bold;");
                    } else if (item.isLowStock()) {
                        setStyle("-fx-background-color: #fff3e0; -fx-text-fill: #ef6c00; -fx-font-weight: bold;");
                    } else if (item.isMediumStock()) {
                        setStyle("-fx-background-color: #f3e5f5; -fx-text-fill: #7b1fa2; -fx-font-weight: bold;");
                    } else {
                        setStyle("-fx-background-color: #e8f5e8; -fx-text-fill: #2e7d32; -fx-font-weight: bold;");
                    }
                }
            }
        });

        productTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                idField.setText(newSelection.getId());
                nameField.setText(newSelection.getName());
                priceField.setText(String.valueOf(newSelection.getPrice()));
                quantityField.setText(String.valueOf(newSelection.getQuantity()));
                thresholdField.setText(String.valueOf(newSelection.getLowStockThreshold()));
                alertEnabledCheckBox.setSelected(newSelection.isAlertEnabled());
                
                // Set category and supplier
                if (categoryComboBox != null) {
                    if (newSelection.getCategoryId() != null) {
                        try {
                            Category cat = categoryDAO.getCategoryById(newSelection.getCategoryId());
                            categoryComboBox.setValue(cat);
                        } catch (Exception e) {
                            categoryComboBox.setValue(null);
                        }
                    } else {
                        categoryComboBox.setValue(null);
                    }
                }
                if (supplierComboBox != null) {
                    if (newSelection.getSupplierId() != null) {
                        try {
                            Supplier sup = supplierDAO.getSupplierById(newSelection.getSupplierId());
                            supplierComboBox.setValue(sup);
                        } catch (Exception e) {
                            supplierComboBox.setValue(null);
                        }
                    } else {
                        supplierComboBox.setValue(null);
                    }
                }
            }
        });
    }

    @FXML
    private void handleViewLowStock() {
        ObservableList<Product> lowStockProducts = FXCollections.observableArrayList(
                productDAO.getLowStockProducts(currentUserId));

        if (lowStockProducts.isEmpty()) {
            messageLabel.setText("No low stock items found");
        } else {
            productTable.setItems(lowStockProducts);
            messageLabel.setText("Showing " + lowStockProducts.size() + " low stock item(s)");
            backButton.setVisible(true);
        }
    }

    @FXML
    private void handleSearch() {
        String searchId = searchField.getText().trim();
        if (searchId.isEmpty()) {
            messageLabel.setText("Please enter a product ID to search");
            return;
        }

        ObservableList<Product> searchResults = FXCollections.observableArrayList(
                productDAO.searchProduct(searchId, currentUserId));

        if (searchResults.isEmpty()) {
            messageLabel.setText("No product found with ID: " + searchId);
            productTable.setItems(FXCollections.observableArrayList());
        } else {
            productTable.setItems(searchResults);
            messageLabel.setText("Found " + searchResults.size() + " product(s)");
            backButton.setVisible(true);
        }
    }

    @FXML
    private void handleShowAll() {
        refreshTable();
        searchField.clear();
        messageLabel.setText("Showing all products");
        backButton.setVisible(false);
    }

    @FXML
    private void handleAddProduct() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());
            int threshold = Integer.parseInt(thresholdField.getText().trim());
            boolean alertEnabled = alertEnabledCheckBox.isSelected();
            Integer categoryId = (categoryComboBox != null && categoryComboBox.getValue() != null) ? categoryComboBox.getValue().getId() : null;
            Integer supplierId = (supplierComboBox != null && supplierComboBox.getValue() != null) ? supplierComboBox.getValue().getId() : null;

            if (id.isEmpty() || name.isEmpty()) {
                messageLabel.setText("Please fill in all required fields");
                return;
            }

            Product product = new Product(id, name, price, quantity, currentUserId, categoryId, supplierId, threshold, alertEnabled);
            if (productDAO.addProduct(product)) {
                messageLabel.setText("Product added successfully");
                clearFields();
                refreshTable();
                updateLowStockCount();

                // Check for low stock alert
                if (product.isLowStock()) {
                    showLowStockAlert(product);
                }
            } else {
                messageLabel.setText("Failed to add product");
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter valid numbers for price, quantity, and threshold");
        }
    }

    @FXML
    private void handleUpdateProduct() {
        try {
            String id = idField.getText().trim();
            String quantityText = quantityField.getText().trim();

            if (id.isEmpty()) {
                messageLabel.setText("Please enter Product ID");
                return;
            }

            if (quantityText.isEmpty()) {
                messageLabel.setText("Please enter new quantity");
                return;
            }

            int newQuantity = Integer.parseInt(quantityText);

            // Check if product exists for this user
            Product existingProduct = productDAO.getProductById(id, currentUserId);
            if (existingProduct == null) {
                messageLabel.setText("Product not found or you don't have permission to update it");
                return;
            }

            // Update only the quantity
            if (productDAO.updateProductQuantity(id, newQuantity, currentUserId)) {
                messageLabel.setText("Product quantity updated successfully");
                clearFields();
                refreshTable();
                updateLowStockCount();
                
                // Check if updated product is now low stock
                Product updatedProduct = productDAO.getProductById(id, currentUserId);
                if (updatedProduct != null && updatedProduct.isLowStock() && updatedProduct.isAlertEnabled()) {
                    showLowStockAlert(updatedProduct);
                }
            } else {
                messageLabel.setText("Failed to update product quantity");
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a valid number for quantity");
        }
    }

    @FXML
    private void handleDeleteProduct() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            messageLabel.setText("Please select a product to delete");
            return;
        }

        if (productDAO.deleteProduct(id, currentUserId)) {
            messageLabel.setText("Product deleted successfully");
            clearFields();
            refreshTable();
            updateLowStockCount();
        } else {
            messageLabel.setText("Failed to delete product");
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) productTable.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        priceField.clear();
        quantityField.clear();
        thresholdField.clear();
        alertEnabledCheckBox.setSelected(true);
        if (categoryComboBox != null) {
            categoryComboBox.setValue(null);
        }
        if (supplierComboBox != null) {
            supplierComboBox.setValue(null);
        }
        productTable.getSelectionModel().clearSelection();
    }

    private void refreshTable() {
        allProducts = FXCollections.observableArrayList(productDAO.getAllProducts(currentUserId));
        productTable.setItems(allProducts);
        backButton.setVisible(false);
    }

    private void updateLowStockCount() {
        int lowStockCount = productDAO.getLowStockCount(currentUserId);
        if (lowStockCount == 0) {
            lowStockCountLabel.setText("No low stock items");
        } else {
            lowStockCountLabel.setText(lowStockCount + " item(s) running low on stock");
        }
    }

    private void showLowStockAlert(Product product) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Low Stock Alert");
        alert.setHeaderText("Product Stock is Running Low!");

        String content = String.format(
                "Product: %s (ID: %s)\n" +
                        "Current Quantity: %d\n" +
                        "Low Stock Threshold: %d\n\n" +
                        "Please consider restocking this item.",
                product.getName(), product.getId(), product.getQuantity(), product.getLowStockThreshold());

        alert.setContentText(content);
        alert.showAndWait();
    }
    
    private void checkAndShowLowStockAlerts() {
        List<Product> lowStockProducts = productDAO.getLowStockProducts(currentUserId);
        
        if (!lowStockProducts.isEmpty()) {
            // Show popup alert for each low stock product with alerts enabled
            for (Product product : lowStockProducts) {
                if (product.isAlertEnabled()) {
                    showLowStockAlert(product);
                }
            }
        }
    }
}