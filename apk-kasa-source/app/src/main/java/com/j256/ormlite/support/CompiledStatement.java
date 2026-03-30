package com.j256.ormlite.support;

import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.field.SqlType;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes2.dex */
public interface CompiledStatement {
    void cancel() throws SQLException;

    void close() throws SQLException;

    void closeQuietly();

    int getColumnCount() throws SQLException;

    String getColumnName(int i11) throws SQLException;

    int runExecute() throws SQLException;

    DatabaseResults runQuery(ObjectCache objectCache) throws SQLException;

    int runUpdate() throws SQLException;

    void setMaxRows(int i11) throws SQLException;

    void setObject(int i11, Object obj, SqlType sqlType) throws SQLException;

    void setQueryTimeout(long j11) throws SQLException;
}
