package com.j256.ormlite.android;

import android.database.Cursor;
import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.db.DatabaseType;
import com.j256.ormlite.db.SqliteAndroidDatabaseType;
import com.j256.ormlite.support.DatabaseResults;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidDatabaseResults implements DatabaseResults {
    private static final int MIN_NUM_COLUMN_NAMES_MAP = 8;
    private static final DatabaseType databaseType = new SqliteAndroidDatabaseType();
    private final Map<String, Integer> columnNameMap;
    private final String[] columnNames;
    private final Cursor cursor;
    private final ObjectCache objectCache;

    public AndroidDatabaseResults(Cursor cursor, ObjectCache objectCache) {
        this.cursor = cursor;
        String[] columnNames = cursor.getColumnNames();
        this.columnNames = columnNames;
        if (columnNames.length >= 8) {
            this.columnNameMap = new HashMap();
            int i11 = 0;
            while (true) {
                String[] strArr = this.columnNames;
                if (i11 >= strArr.length) {
                    break;
                }
                this.columnNameMap.put(strArr[i11], Integer.valueOf(i11));
                i11++;
            }
        } else {
            this.columnNameMap = null;
        }
        this.objectCache = objectCache;
    }

    private int lookupColumn(String str) {
        Map<String, Integer> map = this.columnNameMap;
        if (map != null) {
            Integer num = map.get(str);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }
        int i11 = 0;
        while (true) {
            String[] strArr = this.columnNames;
            if (i11 >= strArr.length) {
                return -1;
            }
            if (strArr[i11].equals(str)) {
                return i11;
            }
            i11++;
        }
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public void close() {
        this.cursor.close();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public void closeQuietly() {
        close();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public int findColumn(String str) throws SQLException {
        int iLookupColumn = lookupColumn(str);
        if (iLookupColumn >= 0) {
            return iLookupColumn;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 4);
        databaseType.appendEscapedEntityName(sb2, str);
        int iLookupColumn2 = lookupColumn(sb2.toString());
        if (iLookupColumn2 >= 0) {
            return iLookupColumn2;
        }
        throw new SQLException("Unknown field '" + str + "' from the Android sqlite cursor, not in:" + Arrays.toString(this.cursor.getColumnNames()));
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean first() {
        return this.cursor.moveToFirst();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public BigDecimal getBigDecimal(int i11) throws SQLException {
        throw new SQLException("Android does not support BigDecimal type.  Use BIG_DECIMAL or BIG_DECIMAL_STRING types");
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public InputStream getBlobStream(int i11) {
        return new ByteArrayInputStream(this.cursor.getBlob(i11));
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean getBoolean(int i11) {
        return (this.cursor.isNull(i11) || this.cursor.getShort(i11) == 0) ? false : true;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public byte getByte(int i11) {
        return (byte) getShort(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public byte[] getBytes(int i11) {
        return this.cursor.getBlob(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public char getChar(int i11) throws SQLException {
        String string = this.cursor.getString(i11);
        if (string == null || string.length() == 0) {
            return (char) 0;
        }
        if (string.length() == 1) {
            return string.charAt(0);
        }
        throw new SQLException("More than 1 character stored in database column: " + i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public int getColumnCount() {
        return this.cursor.getColumnCount();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public String[] getColumnNames() {
        int columnCount = getColumnCount();
        String[] strArr = new String[columnCount];
        for (int i11 = 0; i11 < columnCount; i11++) {
            strArr[i11] = this.cursor.getColumnName(i11);
        }
        return strArr;
    }

    public int getCount() {
        return this.cursor.getCount();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public double getDouble(int i11) {
        return this.cursor.getDouble(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public float getFloat(int i11) {
        return this.cursor.getFloat(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public int getInt(int i11) {
        return this.cursor.getInt(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public long getLong(int i11) {
        return this.cursor.getLong(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public ObjectCache getObjectCache() {
        return this.objectCache;
    }

    public int getPosition() {
        return this.cursor.getPosition();
    }

    public Cursor getRawCursor() {
        return this.cursor;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public short getShort(int i11) {
        return this.cursor.getShort(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public String getString(int i11) {
        return this.cursor.getString(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public Timestamp getTimestamp(int i11) throws SQLException {
        throw new SQLException("Android does not support timestamp.  Use JAVA_DATE_LONG or JAVA_DATE_STRING types");
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean last() {
        return this.cursor.moveToLast();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean moveAbsolute(int i11) {
        return this.cursor.moveToPosition(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean moveRelative(int i11) {
        return this.cursor.move(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean next() {
        return this.cursor.moveToNext();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean previous() {
        return this.cursor.moveToPrevious();
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(super.hashCode());
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean wasNull(int i11) {
        return this.cursor.isNull(i11);
    }

    @Deprecated
    public AndroidDatabaseResults(Cursor cursor, boolean z11, ObjectCache objectCache) {
        this(cursor, objectCache);
    }
}
