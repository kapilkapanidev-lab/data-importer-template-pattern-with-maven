# DataImporter Parent

A Maven multi-module project demonstrating the **Template Method Design Pattern** for importing data from various sources (CSV, XML, Database, etc.) into a target system.

## Project Structure

This is a parent project with several modules:

- **core**: Contains the abstract base class `DataImporter` which defines the template method `importData()`.
- **cvs-importer**: Implementation for importing data from CSV files.
- **xml-importer**: Implementation for importing data from XML files.
- **db-importer**: Implementation for importing data from other databases.

## Template Method Pattern

The `DataImporter` class defines the following workflow:
1. `openSource()`
2. `readData()`
3. `validateData()` (optional, controlled by `shouldValidate()`)
4. `saveToDatabase()`
5. `closeSource()`

Subclasses implement these specific steps while the core logic remains consistent across all importers.

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Building the Project

Run the following command from the root directory:
```bash
mvn clean install
```

## Usage

Each module can be used independently or as part of a larger system. To add a new importer (e.g., JSON), simply create a new module and extend the `DataImporter` class.
