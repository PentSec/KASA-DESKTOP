package com.tplinkra.iot.messagebroker.model;

/* JADX INFO: loaded from: classes7.dex */
public class DatabaseOperation<T> {
    private T newItem;
    private T oldItem;
    private String operation;

    public static final class DatabaseOperationBuilder<T> {
        private T item;
        private String operation;

        public static DatabaseOperationBuilder aDatabaseOperation() {
            return new DatabaseOperationBuilder();
        }

        public DatabaseOperation<T> build() {
            DatabaseOperation<T> databaseOperation = new DatabaseOperation<>();
            databaseOperation.setOperation(this.operation);
            if (OperationCategories.REMOVE.equals(this.operation)) {
                databaseOperation.setOldItem(this.item);
            } else {
                databaseOperation.setNewItem(this.item);
            }
            return databaseOperation;
        }

        public DatabaseOperationBuilder<T> item(T t11) {
            this.item = t11;
            return this;
        }

        public DatabaseOperationBuilder<T> operation(String str) {
            this.operation = str;
            return this;
        }

        private DatabaseOperationBuilder() {
        }
    }

    public static <T> DatabaseOperationBuilder<T> builder() {
        return new DatabaseOperationBuilder<>();
    }

    public T getNewItem() {
        return this.newItem;
    }

    public T getOldItem() {
        return this.oldItem;
    }

    public String getOperation() {
        return this.operation;
    }

    public void setNewItem(T t11) {
        this.newItem = t11;
    }

    public void setOldItem(T t11) {
        this.oldItem = t11;
    }

    public void setOperation(String str) {
        this.operation = str;
    }
}
