package com.j256.ormlite.db;

/* JADX INFO: loaded from: classes2.dex */
public class SqlServerJtdsDatabaseType extends SqlServerDatabaseType {
    private static final String DATABASE_NAME = "SQL Server JTDS";
    private static final String DATABASE_URL_PORTION = "jtds";
    private static final String DRIVER_CLASS_NAME = "net.sourceforge.jtds.jdbc.Driver";

    @Override // com.j256.ormlite.db.SqlServerDatabaseType, com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public String getDatabaseName() {
        return DATABASE_NAME;
    }

    @Override // com.j256.ormlite.db.SqlServerDatabaseType, com.j256.ormlite.db.BaseDatabaseType
    public String getDriverClassName() {
        return DRIVER_CLASS_NAME;
    }

    @Override // com.j256.ormlite.db.SqlServerDatabaseType, com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isDatabaseUrlThisType(String str, String str2) {
        return DATABASE_URL_PORTION.equals(str2);
    }
}
