package com.j256.ormlite.jdbc;

import androidx.core.view.PointerIconCompat;
import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.logger.Logger;
import com.j256.ormlite.logger.LoggerFactory;
import com.j256.ormlite.misc.VersionUtils;
import com.j256.ormlite.stmt.GenericRowMapper;
import com.j256.ormlite.stmt.StatementBuilder;
import com.j256.ormlite.support.CompiledStatement;
import com.j256.ormlite.support.DatabaseConnection;
import com.j256.ormlite.support.DatabaseResults;
import com.j256.ormlite.support.GeneratedKeyHolder;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

/* JADX INFO: loaded from: classes2.dex */
public class JdbcDatabaseConnection implements DatabaseConnection {
    private static final String JDBC_META_TABLE_NAME_COLUMN = "TABLE_NAME";
    private static final String JDBC_VERSION = "VERSION__4.48__";
    private Connection connection;
    private Boolean supportsSavePoints = null;
    private static Logger logger = LoggerFactory.getLogger((Class<?>) JdbcDatabaseConnection.class);
    private static Object[] noArgs = new Object[0];
    private static FieldType[] noArgTypes = new FieldType[0];
    private static GenericRowMapper<Long> longWrapper = new OneLongWrapper();

    private static class OneLongWrapper implements GenericRowMapper<Long> {
        private OneLongWrapper() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.j256.ormlite.stmt.GenericRowMapper
        public Long mapRow(DatabaseResults databaseResults) throws SQLException {
            return Long.valueOf(databaseResults.getLong(0));
        }
    }

    static {
        VersionUtils.checkCoreVersusJdbcVersions(JDBC_VERSION);
    }

    public JdbcDatabaseConnection(Connection connection) {
        this.connection = connection;
        logger.trace("connection opened: {}", connection);
    }

    private Number getIdColumnData(ResultSet resultSet, ResultSetMetaData resultSetMetaData, int i11) throws SQLException {
        int columnType = resultSetMetaData.getColumnType(i11);
        if (columnType == -5 || columnType == 2 || columnType == 3) {
            return Long.valueOf(resultSet.getLong(i11));
        }
        if (columnType == 4) {
            return Integer.valueOf(resultSet.getInt(i11));
        }
        throw new SQLException("Unexpected ID column type " + TypeValMapper.getSqlTypeForTypeVal(columnType) + " (typeVal " + columnType + ") in column " + resultSetMetaData.getColumnName(i11) + "(#" + i11 + ") is not a number");
    }

    private void statementSetArgs(PreparedStatement preparedStatement, Object[] objArr, FieldType[] fieldTypeArr) throws SQLException {
        if (objArr == null) {
            return;
        }
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            int typeValForSqlType = TypeValMapper.getTypeValForSqlType(fieldTypeArr[i11].getSqlType());
            if (obj == null) {
                preparedStatement.setNull(i11 + 1, typeValForSqlType);
            } else {
                preparedStatement.setObject(i11 + 1, obj, typeValForSqlType);
            }
        }
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public void close() throws SQLException {
        this.connection.close();
        logger.trace("connection closed: {}", this.connection);
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public void closeQuietly() {
        try {
            close();
        } catch (SQLException unused) {
        }
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public void commit(Savepoint savepoint) throws SQLException {
        if (savepoint == null) {
            this.connection.commit();
            logger.trace("connection committed");
            return;
        }
        String savepointName = savepoint.getSavepointName();
        if (savepointName != null) {
            savepoint = savepointName;
        }
        this.connection.commit();
        logger.trace("connection is committed for save-point {}", savepoint);
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public CompiledStatement compileStatement(String str, StatementBuilder.StatementType statementType, FieldType[] fieldTypeArr, int i11) throws SQLException {
        if (i11 == -1) {
            i11 = 1003;
        }
        JdbcCompiledStatement jdbcCompiledStatement = new JdbcCompiledStatement(this.connection.prepareStatement(str, i11, PointerIconCompat.TYPE_CROSSHAIR), statementType);
        logger.trace("compiled statement: {}", str);
        return jdbcCompiledStatement;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public int delete(String str, Object[] objArr, FieldType[] fieldTypeArr) throws SQLException {
        return update(str, objArr, fieldTypeArr, "delete");
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public int executeStatement(String str, int i11) throws SQLException {
        if (i11 == -1) {
            i11 = 1003;
        }
        Statement statementCreateStatement = this.connection.createStatement(i11, PointerIconCompat.TYPE_CROSSHAIR);
        statementCreateStatement.execute(str);
        return statementCreateStatement.getUpdateCount();
    }

    public Connection getInternalConnection() {
        return this.connection;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public int insert(String str, Object[] objArr, FieldType[] fieldTypeArr, GeneratedKeyHolder generatedKeyHolder) throws SQLException {
        PreparedStatement preparedStatementPrepareStatement = generatedKeyHolder == null ? this.connection.prepareStatement(str) : this.connection.prepareStatement(str, 1);
        try {
            statementSetArgs(preparedStatementPrepareStatement, objArr, fieldTypeArr);
            int iExecuteUpdate = preparedStatementPrepareStatement.executeUpdate();
            logger.trace("insert statement is prepared and executed: {}", str);
            if (generatedKeyHolder != null) {
                ResultSet generatedKeys = preparedStatementPrepareStatement.getGeneratedKeys();
                ResultSetMetaData metaData = generatedKeys.getMetaData();
                int columnCount = metaData.getColumnCount();
                while (generatedKeys.next()) {
                    for (int i11 = 1; i11 <= columnCount; i11++) {
                        generatedKeyHolder.addKey(getIdColumnData(generatedKeys, metaData, i11));
                    }
                }
            }
            return iExecuteUpdate;
        } finally {
            preparedStatementPrepareStatement.close();
        }
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public boolean isAutoCommit() throws SQLException {
        boolean autoCommit = this.connection.getAutoCommit();
        logger.trace("connection autoCommit is {}", Boolean.valueOf(autoCommit));
        return autoCommit;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public boolean isAutoCommitSupported() {
        return true;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public boolean isClosed() throws SQLException {
        boolean zIsClosed = this.connection.isClosed();
        logger.trace("connection is closed returned {}", Boolean.valueOf(zIsClosed));
        return zIsClosed;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public boolean isTableExists(String str) throws SQLException {
        DatabaseMetaData metaData = this.connection.getMetaData();
        logger.trace("Got meta data from connection");
        ResultSet tables = null;
        try {
            tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});
            if (!tables.next()) {
                tables.close();
                return false;
            }
            int iFindColumn = tables.findColumn(JDBC_META_TABLE_NAME_COLUMN);
            while (!str.equalsIgnoreCase(tables.getString(iFindColumn))) {
                if (!tables.next()) {
                    tables.close();
                    return false;
                }
            }
            tables.close();
            return true;
        } catch (Throwable th2) {
            if (tables != null) {
                tables.close();
            }
            throw th2;
        }
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public long queryForLong(String str) throws SQLException {
        return queryForLong(str, noArgs, noArgTypes);
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public <T> Object queryForOne(String str, Object[] objArr, FieldType[] fieldTypeArr, GenericRowMapper<T> genericRowMapper, ObjectCache objectCache) throws SQLException {
        return queryForOne(str, objArr, fieldTypeArr, genericRowMapper, objectCache, "query for one");
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public void rollback(Savepoint savepoint) throws SQLException {
        if (savepoint == null) {
            this.connection.rollback();
            logger.trace("connection is rolled back");
            return;
        }
        Object savepointName = savepoint.getSavepointName();
        if (savepointName == null) {
            savepointName = savepoint;
        }
        this.connection.rollback(savepoint);
        logger.trace("save-point {} is rolled back", savepointName);
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public void setAutoCommit(boolean z11) throws SQLException {
        this.connection.setAutoCommit(z11);
        logger.trace("connection set autoCommit to {}", Boolean.valueOf(z11));
    }

    public void setInternalConnection(Connection connection) {
        this.connection = connection;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public Savepoint setSavePoint(String str) throws SQLException {
        if (this.supportsSavePoints == null) {
            Boolean boolValueOf = Boolean.valueOf(this.connection.getMetaData().supportsSavepoints());
            this.supportsSavePoints = boolValueOf;
            logger.trace("connection supports save points is {}", boolValueOf);
        }
        if (!this.supportsSavePoints.booleanValue()) {
            return null;
        }
        Savepoint savepoint = this.connection.setSavepoint(str);
        logger.trace("save-point {} set with name {}", savepoint, str);
        return savepoint;
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public int update(String str, Object[] objArr, FieldType[] fieldTypeArr) throws SQLException {
        return update(str, objArr, fieldTypeArr, "update");
    }

    private <T> Object queryForOne(String str, Object[] objArr, FieldType[] fieldTypeArr, GenericRowMapper<T> genericRowMapper, ObjectCache objectCache, String str2) throws SQLException {
        PreparedStatement preparedStatementPrepareStatement = this.connection.prepareStatement(str, 1003, PointerIconCompat.TYPE_CROSSHAIR);
        try {
            statementSetArgs(preparedStatementPrepareStatement, objArr, fieldTypeArr);
            JdbcDatabaseResults jdbcDatabaseResults = new JdbcDatabaseResults(preparedStatementPrepareStatement, preparedStatementPrepareStatement.executeQuery(), objectCache);
            logger.trace("{} statement is prepared and executed: {}", str2, str);
            if (jdbcDatabaseResults.first()) {
                return jdbcDatabaseResults.next() ? DatabaseConnection.MORE_THAN_ONE : genericRowMapper.mapRow(jdbcDatabaseResults);
            }
            preparedStatementPrepareStatement.close();
            return null;
        } finally {
            preparedStatementPrepareStatement.close();
        }
    }

    private int update(String str, Object[] objArr, FieldType[] fieldTypeArr, String str2) throws SQLException {
        PreparedStatement preparedStatementPrepareStatement = this.connection.prepareStatement(str);
        try {
            statementSetArgs(preparedStatementPrepareStatement, objArr, fieldTypeArr);
            int iExecuteUpdate = preparedStatementPrepareStatement.executeUpdate();
            logger.trace("{} statement is prepared and executed returning {}: {}", str2, Integer.valueOf(iExecuteUpdate), str);
            return iExecuteUpdate;
        } finally {
            preparedStatementPrepareStatement.close();
        }
    }

    @Override // com.j256.ormlite.support.DatabaseConnection
    public long queryForLong(String str, Object[] objArr, FieldType[] fieldTypeArr) throws SQLException {
        Object objQueryForOne = queryForOne(str, objArr, fieldTypeArr, longWrapper, null, "query for long");
        if (objQueryForOne == null) {
            throw new SQLException("No results returned in query-for-long: " + str);
        }
        if (objQueryForOne != DatabaseConnection.MORE_THAN_ONE) {
            return ((Long) objQueryForOne).longValue();
        }
        throw new SQLException("More than 1 result returned in query-for-long: " + str);
    }
}
