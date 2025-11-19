# StockXpert – Complete Inventory Management System

A full-featured desktop Inventory Management System built using Java, JavaFX, and MySQL, following a clean MVC + DAO architecture. This documentation explains the project in a beginner-friendly way, including setup, folder paths, technologies used, and how to run the application.

## Overview

StockXpert helps users manage products, categories, suppliers, stock levels, and user accounts. It also includes admin tools, low-stock alerts, automatic database setup, and a clean JavaFX UI.

## Tech Stack

• Java 17 or higher  
• JavaFX (UI + FXML + CSS)  
• MySQL Database  
• JDBC for connectivity  
• Maven for building and dependencies  
• MVC (Model–View–Controller) architecture  
• DAO (Data Access Object) pattern

## Project Structure

src/main/java/com/inventory/  
 App.java – Main JavaFX application entry  
 Main.java – Application launcher  
 TestDB.java – Database connection tester  
 controller/ – JavaFX UI logic  
 dao/ – Database read/write operations  
 model/ – Data entities (User, Product, Category, Supplier…)  
 util/ – Utilities such as DatabaseUtil

src/main/resources/fxml/ – All UI layout files  
src/main/resources/css/ – Styling files

## Dependencies Used (via Maven)

• JavaFX Controls  
• JavaFX FXML  
• MySQL JDBC Connector  
• JavaFX Maven Plugin  
• Maven Compiler Plugin

## Setup Instructions (New Users)

1. Install Java 17 or above.
2. Install MySQL Server and ensure it is running.
3. Create a database named `inventory_db` (or let the app auto-create it).
4. Update MySQL username/password in:  
   src/main/java/com/inventory/util/DatabaseUtil.java
5. Install Maven and ensure `mvn` works in terminal.
6. Clone the project and open a terminal in the project folder.
7. Run the application:  
   mvn clean javafx:run

## How to Run

• Open terminal inside the project folder  
• Run: mvn clean javafx:run  
• Login or register a new user  
• Use admin login screen for admin access

## Features

### User Features

• Register new account  
• Login using email/password  
• Add / update / delete products  
• Category & supplier selection  
• Search and filter products  
• Real-time low-stock alerts  
• Manage only their own products

### Admin Features

• Admin login  
• View all users  
• Delete users  
• View all products  
• Delete all products  
• System-wide low-stock overview  
• Basic statistics

## Database Tables (Auto-created)

• users  
• roles  
• products  
• categories  
• suppliers  
• customers  
• sales  
• purchases  
• stock_logs  
• notifications

## Understanding the Architecture

### MVC Structure

Model – Java classes holding data  
View – FXML UI files  
Controller – JavaFX screen logic  
DAO – Reads/writes data from/to MySQL

### Path Guide

FXML Files: src/main/resources/fxml/  
CSS Styles: src/main/resources/css/  
Models: src/main/java/com/inventory/model/  
Controllers: src/main/java/com/inventory/controller/  
Database Utils: src/main/java/com/inventory/util/

## Common Issues

• mvn not recognized → Install Maven & add to PATH  
• JavaFX errors → Use Java 17+ and correct Maven setup  
• DB connection issues → Check DB username/password in DatabaseUtil.java

## Summary

StockXpert is a complete, scalable, and modular inventory management system ideal for learning real-world architecture and desktop app development. It provides full CRUD functionality, admin tools, low-stock alerts, JavaFX UI, and a professional MVC + DAO structure. This documentation helps new developers quickly understand the project, setup, dependencies, workflow, and all technologies involved.
