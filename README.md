<<<<<<< HEAD
# Diet Planner System

A Java-based application for managing recipes, ingredients, and meals for diet planning.

## Features

- User authentication and management
- Recipe management
- Ingredient tracking
- Meal planning
- Calorie counting

## Database Schema

The system uses MySQL with the following tables:

### User Table
- user_id (INT, PRIMARY KEY)
- fname (VARCHAR(50))
- lname (VARCHAR(50))
- password (VARCHAR(255))
- allergies (TEXT)
- vegetarian (BOOLEAN)

### Recipe Table
- recipe_id (INT, PRIMARY KEY)
- recipe_name (VARCHAR(100))
- date_created (DATE)
- instruction (TEXT)
- prep_time (INT)

### Ingredient Table
- ingredient_id (INT, PRIMARY KEY)
- ingredient_name (VARCHAR(100))
- quantity_in_stock (DOUBLE)
- measurement (VARCHAR(20))
- calorie_count (DOUBLE)

### Meal Table
- meal_id (INT, PRIMARY KEY)
- calorie_count (DOUBLE)
- num_servings (INT)

## Setup Instructions

1. Install MySQL Server
2. Create the database:
   ```sql
   CREATE DATABASE recipedb;
   USE recipedb;
   ```
3. Download MySQL Connector/J:
   - Download the latest version from [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
   - Add the JAR file to your project's classpath
4. The application will automatically create the required tables on first run
5. Compile and run the application:
   ```bash
   javac -cp ".;mysql-connector-java-8.0.xx.jar" src/*.java src/db/*.java src/model/*.java src/ui/*.java
   java -cp ".;mysql-connector-java-8.0.xx.jar" Main
   ```
   (Replace xx with the actual version number of your MySQL Connector/J)

## Dependencies

- MySQL Connector/J (version 8.0 or higher)
- Java Swing (included in JDK)
- MySQL Server (version 8.0 or higher)

## Usage

1. Launch the application
2. Log in with your credentials
3. Use the main menu to:
   - Manage recipes
   - Track ingredients
   - Plan meals
   - View nutritional information

## License

This project is licensed under the MIT License.
=======
## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
>>>>>>> 29964621a7a2bc96a29a0f73c3082d389c919031
