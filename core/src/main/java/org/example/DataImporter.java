package org.example;

public abstract class DataImporter {
    public final void importData() {
        openSource();
        readData();
        if(shouldValidate()) {
            validateData();
        }
        saveToDatabase();
        closeSource();
    }

    protected abstract void openSource();
    protected abstract void readData();
    protected abstract void validateData();
    protected abstract void saveToDatabase();
    protected abstract void closeSource();


    protected boolean shouldValidate() {
        return true;
    }

}
