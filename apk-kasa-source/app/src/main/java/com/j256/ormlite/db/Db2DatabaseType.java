package com.j256.ormlite.db;

import com.j256.ormlite.field.FieldType;
import io.netty.util.internal.StringUtil;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Db2DatabaseType extends BaseDatabaseType {
    private static final String DATABASE_NAME = "DB2";
    private static final String DATABASE_URL_PORTION = "db2";
    private static final String DRIVER_CLASS_NAME = "COM.ibm.db2.jdbc.app.DB2Driver";

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendBooleanType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("SMALLINT");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendByteArrayType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("VARCHAR [] FOR BIT DATA");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendByteType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("SMALLINT");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendEscapedEntityName(StringBuilder sb2, String str) {
        sb2.append(StringUtil.DOUBLE_QUOTE);
        sb2.append(str);
        sb2.append(StringUtil.DOUBLE_QUOTE);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendSerializableType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("VARCHAR [] FOR BIT DATA");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void configureGeneratedId(String str, StringBuilder sb2, FieldType fieldType, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        sb2.append("GENERATED ALWAYS AS IDENTITY ");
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
    public boolean isDatabaseUrlThisType(String str, String str2) {
        return DATABASE_URL_PORTION.equals(str2);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isOffsetSqlSupported() {
        return false;
    }
}
