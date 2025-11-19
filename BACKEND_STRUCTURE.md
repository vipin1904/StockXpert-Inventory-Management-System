# StockXpert Backend Structure Documentation

## Overview
This is a JavaFX-based Inventory Management System with a MySQL database backend. The application follows a layered architecture: **Model-View-Controller (MVC)** pattern with **Data Access Object (DAO)** layer.

---

## Directory Structure

```
src/main/java/com/inventory/
├── App.java                    # Main application entry point
├── Main.java                   # Alternative entry point (delegates to App)
├── TestDB.java                 # Database connection testing utility
├── module-info.java            # Java module configuration
│
├── controller/                 # Controllers (UI logic handlers)
│   ├── LoginController.java
│   ├── SignupController.java
│   ├── AdminLoginController.java
│   ├── AdminController.java
│   └── InventoryController.java
│
├── dao/                        # Data Access Objects (Database operations)
│   ├── UserDAO.java
│   ├── ProductDAO.java
│   ├── CategoryDAO.java
│   └── SupplierDAO.java
│
├── model/                      # Entity/Model classes (Data structures)
│   ├── User.java
│   ├── Product.java
│   ├── Category.java
│   ├── Supplier.java
│   ├── Customer.java
│   ├── Purchase.java
│   ├── Sale.java
│   ├── StockLog.java
│   ├── Notification.java
│   └── Role.java
│
├── util/                       # Utility classes
│   └── DatabaseUtil.java      # Database connection & initialization
│
└── service/                    # Service layer (currently empty)
```

---

## File Details & Roles

### 1. Application Entry Points

#### `App.java`
**Location:** `src/main/java/com/inventory/App.java`  
**Role:** Main JavaFX application entry point
- Extends `Application` class
- Initializes database on startup via `DatabaseUtil.initializeDatabase()`
- Loads the login FXML scene as the first screen
- Sets up the primary stage and window

**Dependencies:**
- `DatabaseUtil` - for database initialization
- FXML files in `/fxml/login.fxml`

---

#### `Main.java`
**Location:** `src/main/java/com/inventory/Main.java`  
**Role:** Alternative entry point that delegates to `App.main()`
- Simple wrapper that calls `App.main(args)`
- Provides flexibility for different entry points

**Dependencies:**
- `App` class

---

#### `TestDB.java`
**Location:** `src/main/java/com/inventory/TestDB.java`  
**Role:** Database connection testing utility
- Tests database initialization
- Verifies database connection status
- Useful for debugging database connectivity issues

**Dependencies:**
- `DatabaseUtil` - for connection and initialization

---

### 2. Utility Classes

#### `DatabaseUtil.java`
**Location:** `src/main/java/com/inventory/util/DatabaseUtil.java`  
**Role:** Database connection manager and schema initializer
- **Connection Management:**
  - Provides `getConnection()` method for database connections
  - Uses MySQL JDBC driver
  - Connection URL: `jdbc:mysql://127.0.0.1:3306/inventory_db`
  
- **Database Initialization:**
  - Creates all required tables if they don't exist:
    - `roles` - User roles (admin, manager, staff)
    - `users` - User accounts
    - `categories` - Product categories
    - `suppliers` - Supplier information
    - `products` - Product inventory
    - `customers` - Customer information
    - `purchases` - Purchase records
    - `sales` - Sales records
    - `stock_logs` - Stock change history
    - `notifications` - System notifications
  - Inserts default roles (admin, manager, staff)
  - Creates default test user (vipin/vp@gmail/12345678)

**Used By:**
- All DAO classes for database connections
- `App.java` for initialization
- `TestDB.java` for testing

---

### 3. Model Classes (Entity/Data Structures)

#### `User.java`
**Location:** `src/main/java/com/inventory/model/User.java`  
**Role:** Represents user account data
- Fields: `id`, `name`, `email`, `password`, `roleId`, `createdAt`
- Used for authentication and user management

**Used By:**
- `UserDAO` - for database operations
- `LoginController`, `SignupController` - for authentication
- `AdminController` - for user management

---

#### `Product.java`
**Location:** `src/main/java/com/inventory/model/Product.java`  
**Role:** Represents product inventory data
- Fields: `id`, `name`, `price`, `quantity`, `userId`, `categoryId`, `supplierId`, `lowStockThreshold`, `alertEnabled`
- **Business Logic Methods:**
  - `isLowStock()` - Checks if quantity <= threshold
  - `isCriticalStock()` - Checks if quantity == 0
  - `isMediumStock()` - Checks if quantity is between threshold and 1.5x threshold
  - `getStockStatus()` - Returns stock status string (CRITICAL/LOW/MEDIUM/GOOD)

**Used By:**
- `ProductDAO` - for database operations
- `InventoryController` - for product management UI
- `AdminController` - for admin product views

---

#### `Category.java`
**Location:** `src/main/java/com/inventory/model/Category.java`  
**Role:** Represents product category data
- Fields: `id`, `name`, `description`
- Used for categorizing products

**Used By:**
- `CategoryDAO` - for database operations
- `InventoryController` - for category selection in product forms

---

#### `Supplier.java`
**Location:** `src/main/java/com/inventory/model/Supplier.java`  
**Role:** Represents supplier information
- Fields: `id`, `name`, `contactPerson`, `phone`, `email`, `address`
- Used for tracking product suppliers

**Used By:**
- `SupplierDAO` - for database operations
- `InventoryController` - for supplier selection in product forms

---

#### `Customer.java`
**Location:** `src/main/java/com/inventory/model/Customer.java`  
**Role:** Represents customer information
- Fields: `id`, `name`, `phone`, `email`, `address`, `createdAt`
- **Note:** Currently defined but not actively used in controllers (reserved for future sales features)

---

#### `Purchase.java`
**Location:** `src/main/java/com/inventory/model/Purchase.java`  
**Role:** Represents purchase transaction data
- Fields: `id`, `productId`, `supplierId`, `quantity`, `purchasePrice`, `purchasedAt`
- **Note:** Currently defined but not actively used in controllers (reserved for future purchase features)

---

#### `Sale.java`
**Location:** `src/main/java/com/inventory/model/Sale.java`  
**Role:** Represents sales transaction data
- Fields: `id`, `productId`, `quantity`, `sellingPrice`, `totalAmount`, `customerId`, `userId`, `soldAt`
- **Note:** Currently defined but not actively used in controllers (reserved for future sales features)

---

#### `StockLog.java`
**Location:** `src/main/java/com/inventory/model/StockLog.java`  
**Role:** Represents stock change history/audit log
- Fields: `id`, `productId`, `oldQuantity`, `newQuantity`, `changeType`, `changedBy`, `changedAt`
- Change types: 'ADD', 'REMOVE', 'UPDATE'
- **Note:** Currently defined but not actively used in controllers (reserved for future audit features)

---

#### `Notification.java`
**Location:** `src/main/java/com/inventory/model/Notification.java`  
**Role:** Represents system notifications
- Fields: `id`, `userId`, `productId`, `message`, `isRead`, `createdAt`
- **Note:** Currently defined but not actively used in controllers (reserved for future notification features)

---

#### `Role.java`
**Location:** `src/main/java/com/inventory/model/Role.java`  
**Role:** Represents user roles
- Fields: `id`, `name`
- **Note:** Currently defined but not actively used in controllers (database has roles table)

---

### 4. DAO Classes (Data Access Objects)

#### `UserDAO.java`
**Location:** `src/main/java/com/inventory/dao/UserDAO.java`  
**Role:** Handles all database operations for User entity

**Methods:**
- `createUser(User user)` - Creates a new user account
- `authenticateUser(String email, String password)` - Validates login credentials
- `isEmailExists(String email)` - Checks if email already exists
- `getAllUsers()` - Retrieves all users (for admin)
- `searchUser(String searchTerm)` - Searches users by name or email
- `deleteUser(int userId)` - Deletes user and their products (cascade)
- `createDefaultTestUser()` - Creates default test user (vipin/vp@gmail/12345678)

**Dependencies:**
- `DatabaseUtil` - for database connections
- `User` model - for data structure

**Used By:**
- `LoginController` - for authentication
- `SignupController` - for user registration
- `AdminController` - for user management
- `DatabaseUtil` - for creating default test user

---

#### `ProductDAO.java`
**Location:** `src/main/java/com/inventory/dao/ProductDAO.java`  
**Role:** Handles all database operations for Product entity

**Methods:**
- `addProduct(Product product)` - Adds new product
- `updateProduct(Product product)` - Updates product details
- `updateProductQuantity(String productId, int newQuantity, int userId)` - Updates only quantity
- `deleteProduct(String productId, int userId)` - Deletes a product
- `deleteAllProducts()` - Deletes all products (admin only)
- `getAllProducts(int userId)` - Gets all products for a specific user
- `getAllProducts()` - Gets all products (admin view)
- `getProduct(String productId, int userId)` - Gets single product
- `getProductById(String productId, int userId)` - Gets product by ID
- `searchProduct(String productId, int userId)` - Searches product for user
- `searchProductForAdmin(String productId)` - Searches product for admin
- `getLowStockProducts(int userId)` - Gets low stock products for user
- `getLowStockProducts()` - Gets all low stock products (admin)
- `updateLowStockThreshold(String productId, int threshold, int userId)` - Updates threshold
- `toggleAlertEnabled(String productId, boolean enabled, int userId)` - Toggles alert
- `getLowStockCount(int userId)` - Counts low stock items

**Dependencies:**
- `DatabaseUtil` - for database connections
- `Product` model - for data structure

**Used By:**
- `InventoryController` - for product CRUD operations
- `AdminController` - for admin product management

---

#### `CategoryDAO.java`
**Location:** `src/main/java/com/inventory/dao/CategoryDAO.java`  
**Role:** Handles all database operations for Category entity

**Methods:**
- `addCategory(Category category)` - Adds new category
- `getAllCategories()` - Retrieves all categories
- `getCategoryById(int id)` - Gets category by ID

**Dependencies:**
- `DatabaseUtil` - for database connections
- `Category` model - for data structure

**Used By:**
- `InventoryController` - for loading categories in dropdown

---

#### `SupplierDAO.java`
**Location:** `src/main/java/com/inventory/dao/SupplierDAO.java`  
**Role:** Handles all database operations for Supplier entity

**Methods:**
- `addSupplier(Supplier supplier)` - Adds new supplier
- `getAllSuppliers()` - Retrieves all suppliers
- `getSupplierById(int id)` - Gets supplier by ID

**Dependencies:**
- `DatabaseUtil` - for database connections
- `Supplier` model - for data structure

**Used By:**
- `InventoryController` - for loading suppliers in dropdown

---

### 5. Controller Classes (UI Logic Handlers)

#### `LoginController.java`
**Location:** `src/main/java/com/inventory/controller/LoginController.java`  
**Role:** Handles user login screen logic

**Features:**
- User authentication via email/password
- Navigation to inventory screen on successful login
- Navigation to signup screen
- Navigation to admin login screen
- Exit application

**Methods:**
- `handleLogin()` - Authenticates user and navigates to inventory
- `handleSignup()` - Navigates to signup screen
- `handleAdminLogin()` - Navigates to admin login screen
- `handleExit()` - Exits application

**Dependencies:**
- `UserDAO` - for authentication
- `User` model - for user data
- `InventoryController` - for setting current user ID

**FXML:** `/fxml/login.fxml`

---

#### `SignupController.java`
**Location:** `src/main/java/com/inventory/controller/SignupController.java`  
**Role:** Handles user registration screen logic

**Features:**
- User registration with validation
- Email uniqueness check
- Password confirmation validation
- Navigation back to login

**Methods:**
- `handleSignUp()` - Creates new user account
- `handleBackToLogin()` - Returns to login screen

**Dependencies:**
- `UserDAO` - for user creation
- `User` model - for user data

**FXML:** `/fxml/signup.fxml`

---

#### `AdminLoginController.java`
**Location:** `src/main/java/com/inventory/controller/AdminLoginController.java`  
**Role:** Handles admin login screen logic

**Features:**
- Hardcoded admin credentials (admin123/admin@123)
- Navigation to admin panel on successful login
- Navigation back to login screen

**Methods:**
- `handleAdminLogin()` - Validates admin credentials and navigates to admin panel
- `handleCancel()` - Returns to login screen

**Dependencies:**
- None (hardcoded credentials)

**FXML:** `/fxml/admin_login.fxml`

---

#### `AdminController.java`
**Location:** `src/main/java/com/inventory/controller/AdminController.java`  
**Role:** Handles admin panel screen logic

**Features:**
- User management (view, search, delete)
- Product management (view, search, delete all)
- Low stock monitoring (view all low stock items)
- Statistics overview

**Methods:**
- `initialize()` - Sets up tables and loads data
- `setupTables()` - Configures table columns
- `refreshData()` - Reloads all data
- `handleSearchUsers()` - Searches users
- `handleShowAllUsers()` - Shows all users
- `handleSearchProducts()` - Searches products
- `handleShowAllProducts()` - Shows all products
- `handleDeleteUser()` - Deletes selected user
- `handleDeleteProduct()` - Deletes selected product
- `handleDeleteAllProducts()` - Deletes all products
- `handleLogout()` - Returns to login screen
- `handleRefreshLowStock()` - Refreshes low stock data
- `updateLowStockOverview()` - Updates statistics

**Dependencies:**
- `UserDAO` - for user operations
- `ProductDAO` - for product operations
- `User` and `Product` models

**FXML:** `/fxml/admin.fxml`

---

#### `InventoryController.java`
**Location:** `src/main/java/com/inventory/controller/InventoryController.java`  
**Role:** Handles main inventory management screen logic

**Features:**
- Product CRUD operations (Create, Read, Update, Delete)
- Product search and filtering
- Low stock alerts and monitoring
- Category and supplier selection
- Stock status visualization (color-coded rows)

**Methods:**
- `initialize()` - Sets up tables and loads categories/suppliers
- `setCurrentUserId(int userId)` - Sets logged-in user ID
- `setupTable()` - Configures product table with row styling
- `loadCategoriesAndSuppliers()` - Loads dropdown data
- `handleAddProduct()` - Adds new product
- `handleUpdateProduct()` - Updates product quantity
- `handleDeleteProduct()` - Deletes product
- `handleSearch()` - Searches products by ID
- `handleShowAll()` - Shows all user's products
- `handleViewLowStock()` - Filters low stock items
- `handleLogout()` - Returns to login screen
- `handleClearFields()` - Clears form fields
- `refreshTable()` - Reloads product table
- `updateLowStockCount()` - Updates low stock counter
- `showLowStockAlert(Product product)` - Shows alert dialog
- `checkAndShowLowStockAlerts()` - Checks and displays alerts on login

**Dependencies:**
- `ProductDAO` - for product operations
- `CategoryDAO` - for category data
- `SupplierDAO` - for supplier data
- `Product`, `Category`, `Supplier` models

**FXML:** `/fxml/inventory.fxml`

---

### 6. Configuration Files

#### `module-info.java`
**Location:** `src/main/java/module-info.java`  
**Role:** Java module configuration

**Dependencies:**
- `javafx.controls` - JavaFX UI controls
- `javafx.fxml` - FXML loading
- `java.sql` - SQL database operations
- `mysql.connector.j` - MySQL JDBC driver

**Exports:**
- `com.inventory` package
- `com.inventory.controller` package

**Opens:**
- `com.inventory` to `javafx.fxml`
- `com.inventory.controller` to `javafx.fxml`
- `com.inventory.model` to `javafx.base`

---

## Interconnection Flow

### Application Startup Flow:
```
Main.java → App.java → DatabaseUtil.initializeDatabase() → [Creates Tables]
         ↓
    Login Screen (LoginController)
```

### User Authentication Flow:
```
LoginController.handleLogin()
    ↓
UserDAO.authenticateUser()
    ↓
DatabaseUtil.getConnection()
    ↓
[MySQL Database]
    ↓
If successful → InventoryController.setCurrentUserId()
```

### Product Management Flow:
```
InventoryController.handleAddProduct()
    ↓
ProductDAO.addProduct()
    ↓
DatabaseUtil.getConnection()
    ↓
[MySQL Database]
    ↓
Refresh UI → InventoryController.refreshTable()
```

### Admin Operations Flow:
```
AdminLoginController.handleAdminLogin()
    ↓
[Hardcoded Credentials Check]
    ↓
AdminController.initialize()
    ↓
UserDAO.getAllUsers() + ProductDAO.getAllProducts()
    ↓
DatabaseUtil.getConnection()
    ↓
[MySQL Database]
```

---

## Database Schema Relationships

```
users
  ├── role_id → roles(id)
  └── id → products(user_id)

products
  ├── user_id → users(id)
  ├── category_id → categories(id)
  └── supplier_id → suppliers(id)

purchases
  ├── product_id → products(id)
  └── supplier_id → suppliers(id)

sales
  ├── product_id → products(id)
  ├── customer_id → customers(id)
  └── user_id → users(id)

stock_logs
  ├── product_id → products(id)
  └── changed_by → users(id)

notifications
  ├── user_id → users(id)
  └── product_id → products(id)
```

---

## Key Design Patterns

1. **MVC (Model-View-Controller):**
   - Models: Entity classes in `model/`
   - Views: FXML files in `resources/fxml/`
   - Controllers: Classes in `controller/`

2. **DAO (Data Access Object):**
   - All database operations isolated in `dao/` package
   - Controllers never directly access database

3. **Separation of Concerns:**
   - UI logic in controllers
   - Data access in DAOs
   - Business logic in models (e.g., `Product.isLowStock()`)
   - Database utilities in `util/`

---

## Notes

1. **Service Layer:** The `service/` directory exists but is empty. This could be used for business logic that doesn't belong in controllers or DAOs.

2. **Unused Models:** Several model classes (`Customer`, `Purchase`, `Sale`, `StockLog`, `Notification`, `Role`) are defined but not actively used in controllers. They are likely reserved for future features.

3. **Admin Authentication:** Currently uses hardcoded credentials. Consider moving to database-based authentication.

4. **Password Security:** Passwords are stored in plain text. Consider implementing password hashing (e.g., BCrypt).

5. **Database Connection:** Connection details are hardcoded in `DatabaseUtil`. Consider using configuration files or environment variables.

---

## Summary

The backend follows a clean, layered architecture:
- **Entry Points:** `App.java`, `Main.java`, `TestDB.java`
- **Controllers:** Handle UI logic and user interactions (5 files)
- **DAOs:** Handle all database operations (4 files)
- **Models:** Represent data structures (10 files)
- **Utilities:** Database connection and initialization (1 file)

All components are interconnected through:
- Controllers → DAOs → DatabaseUtil → MySQL Database
- Models are used by both Controllers and DAOs
- DatabaseUtil is the central connection point for all database operations






