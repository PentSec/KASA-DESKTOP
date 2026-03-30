package com.j256.ormlite.db;

import com.j256.ormlite.field.FieldType;
import io.netty.util.internal.StringUtil;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NetezzaDatabaseType extends BaseDatabaseType {
    private static final String DATABASE_NAME = "Netezza";
    private static final String DATABASE_URL_PORTION = "netezza";
    private static final String DRIVER_CLASS_NAME = "org.netezza.Driver";

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendByteType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("BYTEINT");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendEscapedEntityName(StringBuilder sb2, String str) {
        sb2.append(StringUtil.DOUBLE_QUOTE);
        sb2.append(str);
        sb2.append(StringUtil.DOUBLE_QUOTE);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendSelectNextValFromSequence(StringBuilder sb2, String str) {
        sb2.append("SELECT NEXT VALUE FOR ");
        appendEscapedWord(sb2, str);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void configureGeneratedIdSequence(StringBuilder sb2, FieldType fieldType, List<String> list, List<String> list2, List<String> list3) {
        String generatedIdSequence = fieldType.getGeneratedIdSequence();
        StringBuilder sb3 = new StringBuilder(64);
        sb3.append("CREATE SEQUENCE ");
        appendEscapedEntityName(sb3, generatedIdSequence);
        list.add(sb3.toString());
        configureId(sb2, fieldType, list, list2, list3);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void dropColumnArg(FieldType fieldType, List<String> list, List<String> list2) {
        if (fieldType.isGeneratedIdSequence()) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("DROP SEQUENCE ");
            appendEscapedEntityName(sb2, fieldType.getGeneratedIdSequence());
            list2.add(sb2.toString());
        }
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
    public boolean isIdSequenceNeeded() {
        return true;
    }
}
