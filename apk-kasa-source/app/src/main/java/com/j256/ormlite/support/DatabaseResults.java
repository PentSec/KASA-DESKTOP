package com.j256.ormlite.support;

import com.j256.ormlite.dao.ObjectCache;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes2.dex */
public interface DatabaseResults {
    void close() throws SQLException;

    void closeQuietly();

    int findColumn(String str) throws SQLException;

    boolean first() throws SQLException;

    BigDecimal getBigDecimal(int i11) throws SQLException;

    InputStream getBlobStream(int i11) throws SQLException;

    boolean getBoolean(int i11) throws SQLException;

    byte getByte(int i11) throws SQLException;

    byte[] getBytes(int i11) throws SQLException;

    char getChar(int i11) throws SQLException;

    int getColumnCount() throws SQLException;

    String[] getColumnNames() throws SQLException;

    double getDouble(int i11) throws SQLException;

    float getFloat(int i11) throws SQLException;

    int getInt(int i11) throws SQLException;

    long getLong(int i11) throws SQLException;

    ObjectCache getObjectCache();

    short getShort(int i11) throws SQLException;

    String getString(int i11) throws SQLException;

    Timestamp getTimestamp(int i11) throws SQLException;

    boolean last() throws SQLException;

    boolean moveAbsolute(int i11) throws SQLException;

    boolean moveRelative(int i11) throws SQLException;

    boolean next() throws SQLException;

    boolean previous() throws SQLException;

    boolean wasNull(int i11) throws SQLException;
}
