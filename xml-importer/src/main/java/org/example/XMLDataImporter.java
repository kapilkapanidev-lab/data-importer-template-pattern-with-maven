package org.example;

public class XMLDataImporter extends DataImporter {

    @Override
    protected void openSource() {
        System.out.println("Opened XML Source");

    }

    @Override
    protected void readData() {
        System.out.println("Read XML Source");

    }

    @Override
    protected void validateData() {
        System.out.println("Validated XML Source");

    }

    @Override
    protected void saveToDatabase() {
        System.out.println("Saved XML Source");

    }

    @Override
    protected void closeSource() {
        System.out.println("Closed XML Source");

    }

    @Override
    protected boolean shouldValidate() {
        return super.shouldValidate();
    }
}
