package com.j256.ormlite.db;

/* JADX INFO: loaded from: classes2.dex */
public class GenericOdbcDatabaseType extends BaseDatabaseType {
    private static final String DATABASE_NAME = "ODBC";
    private static final String DATABASE_URL_PORTION = "odbc";
    private static final String DRIVER_CLASS_NAME = "sun.jdbc.odbc.JdbcOdbcDriver";

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public String getDatabaseName() {
        return DATABASE_NAME;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected String getDriverClassName() {
        return DRIVER_CLASS_NAME;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isDatabaseUrlThisType(String str, String str2) {
        return DATABASE_URL_PORTION.equals(str2);
    }
}
