package com.j256.ormlite.db;

import com.j256.ormlite.field.FieldType;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MysqlDatabaseType extends BaseDatabaseType {
    private static final String DATABASE_NAME = "MySQL";
    private static final String DATABASE_URL_PORTION = "mysql";
    public static final String DEFAULT_CREATE_TABLE_SUFFIX = "ENGINE=InnoDB";
    private static final String DRIVER_CLASS_NAME = "com.mysql.jdbc.Driver";
    private String createTableSuffix = DEFAULT_CREATE_TABLE_SUFFIX;

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendBooleanType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("TINYINT(1)");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendCreateTableSuffix(StringBuilder sb2) {
        sb2.append(this.createTableSuffix);
        sb2.append(' ');
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendDateType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("DATETIME");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void configureGeneratedId(String str, StringBuilder sb2, FieldType fieldType, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        sb2.append("AUTO_INCREMENT ");
        configureId(sb2, fieldType, list, list3, list4);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public String getDatabaseName() {
        return DATABASE_NAME;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected String getDriverClassName() {
        return DRIVER_CLASS_NAME;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isCreateIfNotExistsSupported() {
        return true;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isCreateIndexIfNotExistsSupported() {
        return false;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isDatabaseUrlThisType(String str, String str2) {
        return DATABASE_URL_PORTION.equals(str2);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isTruncateSupported() {
        return true;
    }

    public void setCreateTableSuffix(String str) {
        this.createTableSuffix = str;
    }
}
