package com.j256.ormlite.jdbc;

import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.field.SqlType;
import com.j256.ormlite.stmt.StatementBuilder;
import com.j256.ormlite.support.CompiledStatement;
import com.j256.ormlite.support.DatabaseResults;
import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes2.dex */
public class JdbcCompiledStatement implements CompiledStatement {
    private ResultSetMetaData metaData = null;
    private final PreparedStatement preparedStatement;
    private final StatementBuilder.StatementType type;

    public JdbcCompiledStatement(PreparedStatement preparedStatement, StatementBuilder.StatementType statementType) {
        this.preparedStatement = preparedStatement;
        this.type = statementType;
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public void cancel() throws SQLException {
        this.preparedStatement.cancel();
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public void close() throws SQLException {
        this.preparedStatement.close();
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public void closeQuietly() {
        try {
            close();
        } catch (SQLException unused) {
        }
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public int getColumnCount() throws SQLException {
        if (this.metaData == null) {
            this.metaData = this.preparedStatement.getMetaData();
        }
        return this.metaData.getColumnCount();
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public String getColumnName(int i11) throws SQLException {
        if (this.metaData == null) {
            this.metaData = this.preparedStatement.getMetaData();
        }
        return this.metaData.getColumnName(i11 + 1);
    }

    boolean getMoreResults() throws SQLException {
        return this.preparedStatement.getMoreResults();
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public int runExecute() throws SQLException {
        if (this.type.isOkForExecute()) {
            this.preparedStatement.execute();
            return this.preparedStatement.getUpdateCount();
        }
        throw new IllegalArgumentException("Cannot call execute on a " + this.type + " statement");
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public DatabaseResults runQuery(ObjectCache objectCache) throws SQLException {
        if (this.type.isOkForQuery()) {
            PreparedStatement preparedStatement = this.preparedStatement;
            return new JdbcDatabaseResults(preparedStatement, preparedStatement.executeQuery(), objectCache);
        }
        throw new IllegalArgumentException("Cannot call query on a " + this.type + " statement");
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public int runUpdate() throws SQLException {
        if (this.type.isOkForUpdate()) {
            return this.preparedStatement.executeUpdate();
        }
        throw new IllegalArgumentException("Cannot call update on a " + this.type + " statement");
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public void setMaxRows(int i11) throws SQLException {
        this.preparedStatement.setMaxRows(i11);
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public void setObject(int i11, Object obj, SqlType sqlType) throws SQLException {
        if (obj == null) {
            this.preparedStatement.setNull(i11 + 1, TypeValMapper.getTypeValForSqlType(sqlType));
        } else {
            this.preparedStatement.setObject(i11 + 1, obj, TypeValMapper.getTypeValForSqlType(sqlType));
        }
    }

    @Override // com.j256.ormlite.support.CompiledStatement
    public void setQueryTimeout(long j11) throws SQLException {
        this.preparedStatement.setQueryTimeout(Long.valueOf(j11).intValue() / 1000);
    }
}
