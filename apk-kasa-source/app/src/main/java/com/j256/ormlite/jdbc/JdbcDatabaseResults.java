package com.j256.ormlite.jdbc;

import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.support.DatabaseResults;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Blob;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes2.dex */
public class JdbcDatabaseResults implements DatabaseResults {
    private boolean first = true;
    private final ResultSetMetaData metaData;
    private final ObjectCache objectCache;
    private final PreparedStatement preparedStmt;
    private final ResultSet resultSet;

    public JdbcDatabaseResults(PreparedStatement preparedStatement, ResultSet resultSet, ObjectCache objectCache) throws SQLException {
        this.preparedStmt = preparedStatement;
        this.resultSet = resultSet;
        this.metaData = resultSet.getMetaData();
        this.objectCache = objectCache;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public void close() throws SQLException {
        this.resultSet.close();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public void closeQuietly() {
        try {
            close();
        } catch (SQLException unused) {
        }
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public int findColumn(String str) throws SQLException {
        return this.resultSet.findColumn(str) - 1;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean first() throws SQLException {
        if (!this.first) {
            return this.resultSet.first();
        }
        this.first = false;
        return next();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public BigDecimal getBigDecimal(int i11) throws SQLException {
        return this.resultSet.getBigDecimal(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public InputStream getBlobStream(int i11) throws SQLException {
        Blob blob = this.resultSet.getBlob(i11 + 1);
        if (blob == null) {
            return null;
        }
        return blob.getBinaryStream();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean getBoolean(int i11) throws SQLException {
        return this.resultSet.getBoolean(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public byte getByte(int i11) throws SQLException {
        return this.resultSet.getByte(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public byte[] getBytes(int i11) throws SQLException {
        return this.resultSet.getBytes(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public char getChar(int i11) throws SQLException {
        String string = this.resultSet.getString(i11 + 1);
        if (string == null || string.length() == 0) {
            return (char) 0;
        }
        if (string.length() == 1) {
            return string.charAt(0);
        }
        throw new SQLException("More than 1 character stored in database column: " + i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public int getColumnCount() throws SQLException {
        return this.metaData.getColumnCount();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public String[] getColumnNames() throws SQLException {
        int columnCount = this.metaData.getColumnCount();
        String[] strArr = new String[columnCount];
        int i11 = 0;
        while (i11 < columnCount) {
            int i12 = i11 + 1;
            strArr[i11] = this.metaData.getColumnName(i12);
            i11 = i12;
        }
        return strArr;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public double getDouble(int i11) throws SQLException {
        return this.resultSet.getDouble(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public float getFloat(int i11) throws SQLException {
        return this.resultSet.getFloat(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public int getInt(int i11) throws SQLException {
        return this.resultSet.getInt(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public long getLong(int i11) throws SQLException {
        return this.resultSet.getLong(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public ObjectCache getObjectCache() {
        return this.objectCache;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public short getShort(int i11) throws SQLException {
        return this.resultSet.getShort(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public String getString(int i11) throws SQLException {
        return this.resultSet.getString(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public Timestamp getTimestamp(int i11) throws SQLException {
        return this.resultSet.getTimestamp(i11 + 1);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean last() throws SQLException {
        return this.resultSet.last();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean moveAbsolute(int i11) throws SQLException {
        return this.resultSet.absolute(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean moveRelative(int i11) throws SQLException {
        return this.resultSet.relative(i11);
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean next() throws SQLException {
        if (this.resultSet.next()) {
            return true;
        }
        if (this.preparedStmt.getMoreResults()) {
            return this.resultSet.next();
        }
        return false;
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean previous() throws SQLException {
        return this.resultSet.previous();
    }

    @Override // com.j256.ormlite.support.DatabaseResults
    public boolean wasNull(int i11) throws SQLException {
        return this.resultSet.wasNull();
    }
}
