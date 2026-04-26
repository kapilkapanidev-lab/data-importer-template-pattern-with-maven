package org.example;

public class CSVDataImporter extends DataImporter {

    @Override
    protected void openSource() {
        System.out.println("Opened CSV Source");
    }

    @Override
    protected void readData() {
        System.out.println("Reading CSV Source");

    }

    @Override
    protected void validateData() {
        System.out.println("Validated CSV Source");

    }

    @Override
    protected void saveToDatabase() {
        System.out.println("Saved CSV Source");

    }

    @Override
    protected void closeSource() {
        System.out.println("Closed CSV Source");

    }
}
