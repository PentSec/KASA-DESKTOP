package com.j256.ormlite.db;

import com.j256.ormlite.field.BaseFieldConverter;
import com.j256.ormlite.field.DataPersister;
import com.j256.ormlite.field.FieldConverter;
import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.field.SqlType;
import com.j256.ormlite.support.DatabaseResults;
import io.netty.util.internal.StringUtil;
import java.sql.SQLException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OracleDatabaseType extends BaseDatabaseType {
    private static final String BOOLEAN_INTEGER_FORMAT = "integer";
    private static final String DATABASE_NAME = "Oracle";
    private static final String DATABASE_URL_PORTION = "oracle";
    private static final String DRIVER_CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
    private static final FieldConverter booleanConverter = new BooleanFieldConverter();

    /* JADX INFO: renamed from: com.j256.ormlite.db.OracleDatabaseType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$j256$ormlite$field$SqlType;

        static {
            int[] iArr = new int[SqlType.values().length];
            $SwitchMap$com$j256$ormlite$field$SqlType = iArr;
            try {
                iArr[SqlType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    protected static class BooleanFieldConverter extends BaseFieldConverter {
        private static final String TRUE_FALSE_FORMAT = "10";

        protected BooleanFieldConverter() {
        }

        private String getTrueFalseFormat(FieldType fieldType) throws SQLException {
            String format = fieldType.getFormat();
            if (format == null) {
                return TRUE_FALSE_FORMAT;
            }
            if (format.equalsIgnoreCase("integer")) {
                return "integer";
            }
            if (format.length() == 2 && format.charAt(0) != format.charAt(1)) {
                return format;
            }
            throw new SQLException("Invalid boolean format must have 2 different characters that represent true/false like \"10\": " + format);
        }

        @Override // com.j256.ormlite.field.BaseFieldConverter, com.j256.ormlite.field.FieldConverter
        public SqlType getSqlType() {
            return SqlType.CHAR;
        }

        @Override // com.j256.ormlite.field.BaseFieldConverter, com.j256.ormlite.field.FieldConverter
        public Object javaToSqlArg(FieldType fieldType, Object obj) throws SQLException {
            String trueFalseFormat = getTrueFalseFormat(fieldType);
            if (trueFalseFormat == "integer") {
                return ((Boolean) obj).booleanValue() ? 1 : 0;
            }
            return Character.valueOf(((Boolean) obj).booleanValue() ? trueFalseFormat.charAt(0) : trueFalseFormat.charAt(1));
        }

        @Override // com.j256.ormlite.field.BaseFieldConverter, com.j256.ormlite.field.FieldConverter
        public Object parseDefaultString(FieldType fieldType, String str) throws SQLException {
            return javaToSqlArg(fieldType, Boolean.valueOf(Boolean.parseBoolean(str)));
        }

        @Override // com.j256.ormlite.field.BaseFieldConverter, com.j256.ormlite.field.FieldConverter
        public Object resultStringToJava(FieldType fieldType, String str, int i11) throws SQLException {
            return str.length() == 0 ? Boolean.FALSE : sqlArgToJava(fieldType, Character.valueOf(str.charAt(0)), i11);
        }

        @Override // com.j256.ormlite.field.BaseFieldConverter, com.j256.ormlite.field.FieldConverter
        public Object resultToSqlArg(FieldType fieldType, DatabaseResults databaseResults, int i11) throws SQLException {
            return Character.valueOf(databaseResults.getChar(i11));
        }

        @Override // com.j256.ormlite.field.BaseFieldConverter, com.j256.ormlite.field.FieldConverter
        public Object sqlArgToJava(FieldType fieldType, Object obj, int i11) throws SQLException {
            String trueFalseFormat = getTrueFalseFormat(fieldType);
            return trueFalseFormat == "integer" ? ((Integer) obj).intValue() == 0 ? Boolean.FALSE : Boolean.TRUE : ((Character) obj).charValue() == trueFalseFormat.charAt(0) ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendBigDecimalNumericType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("NUMBER(*," + i11 + ")");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendBooleanType(StringBuilder sb2, FieldType fieldType, int i11) {
        if ("integer".equalsIgnoreCase(fieldType.getFormat())) {
            sb2.append("INTEGER");
        } else {
            sb2.append("CHAR(1)");
        }
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendByteArrayType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("LONG RAW");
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
    protected void appendLongStringType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("LONG");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendLongType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("NUMERIC");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public void appendSelectNextValFromSequence(StringBuilder sb2, String str) {
        sb2.append("SELECT ");
        appendEscapedEntityName(sb2, str);
        sb2.append(".nextval FROM dual");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendSerializableType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("LONG RAW");
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void appendStringType(StringBuilder sb2, FieldType fieldType, int i11) {
        sb2.append("VARCHAR2(");
        sb2.append(i11);
        sb2.append(")");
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
    public FieldConverter getFieldConverter(DataPersister dataPersister) {
        return AnonymousClass1.$SwitchMap$com$j256$ormlite$field$SqlType[dataPersister.getSqlType().ordinal()] != 1 ? super.getFieldConverter(dataPersister) : booleanConverter;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public String getPingStatement() {
        return "SELECT 1 FROM DUAL";
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isBatchUseTransaction() {
        return true;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isDatabaseUrlThisType(String str, String str2) {
        return DATABASE_URL_PORTION.equals(str2);
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isEntityNamesMustBeUpCase() {
        return true;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isIdSequenceNeeded() {
        return true;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isOffsetSqlSupported() {
        return false;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType, com.j256.ormlite.db.DatabaseType
    public boolean isSelectSequenceBeforeInsert() {
        return true;
    }

    @Override // com.j256.ormlite.db.BaseDatabaseType
    protected void configureId(StringBuilder sb2, FieldType fieldType, List<String> list, List<String> list2, List<String> list3) {
    }
}
