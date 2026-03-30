package com.j256.ormlite.jdbc;

import com.j256.ormlite.db.DatabaseType;
import com.j256.ormlite.db.DatabaseTypeUtils;
import com.j256.ormlite.logger.Logger;
import com.j256.ormlite.logger.LoggerFactory;
import com.j256.ormlite.support.BaseConnectionSource;
import com.j256.ormlite.support.DatabaseConnection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.sql.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public class DataSourceConnectionSource extends BaseConnectionSource {
    private static Logger logger = LoggerFactory.getLogger((Class<?>) DataSourceConnectionSource.class);
    private DataSource dataSource;
    private DatabaseType databaseType;
    private String databaseUrl;
    private boolean initialized = false;

    public DataSourceConnectionSource() {
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void clearSpecialConnection(DatabaseConnection databaseConnection) {
        clearSpecial(databaseConnection, logger);
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void close() throws SQLException {
        if (this.initialized) {
            return;
        }
        throw new SQLException(getClass().getSimpleName() + ".initialize() was not called");
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void closeQuietly() {
        try {
            close();
        } catch (SQLException unused) {
        }
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public DatabaseType getDatabaseType() {
        if (this.initialized) {
            return this.databaseType;
        }
        throw new IllegalStateException(getClass().getSimpleName() + ".initialize() was not called");
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public DatabaseConnection getReadOnlyConnection() throws SQLException {
        if (this.initialized) {
            return getReadWriteConnection();
        }
        throw new SQLException(getClass().getSimpleName() + ".initialize() was not called");
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public DatabaseConnection getReadWriteConnection() throws SQLException {
        if (this.initialized) {
            DatabaseConnection savedConnection = getSavedConnection();
            return savedConnection != null ? savedConnection : new JdbcDatabaseConnection(this.dataSource.getConnection());
        }
        throw new SQLException(getClass().getSimpleName() + ".initialize() was not called");
    }

    public void initialize() throws SQLException {
        if (this.initialized) {
            return;
        }
        if (this.dataSource == null) {
            throw new IllegalStateException("dataSource was never set on " + getClass().getSimpleName());
        }
        if (this.databaseType == null) {
            String str = this.databaseUrl;
            if (str == null) {
                throw new IllegalStateException("either the databaseUri or the databaseType must be set on " + getClass().getSimpleName());
            }
            this.databaseType = DatabaseTypeUtils.createDatabaseType(str);
        }
        this.databaseType.loadDriver();
        String str2 = this.databaseUrl;
        if (str2 != null) {
            this.databaseType.setDriver(DriverManager.getDriver(str2));
        }
        this.initialized = true;
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public boolean isOpen() {
        return true;
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void releaseConnection(DatabaseConnection databaseConnection) throws SQLException {
        if (this.initialized) {
            if (isSavedConnection(databaseConnection)) {
                return;
            }
            databaseConnection.close();
        } else {
            throw new SQLException(getClass().getSimpleName() + ".initialize() was not called");
        }
    }

    @Override // com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public boolean saveSpecialConnection(DatabaseConnection databaseConnection) throws SQLException {
        return saveSpecial(databaseConnection);
    }

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setDatabaseType(DatabaseType databaseType) {
        this.databaseType = databaseType;
    }

    public void setDatabaseUrl(String str) {
        this.databaseUrl = str;
    }

    public DataSourceConnectionSource(DataSource dataSource, String str) throws SQLException {
        this.dataSource = dataSource;
        this.databaseUrl = str;
        initialize();
    }

    public DatabaseConnection getReadOnlyConnection(String str, String str2) throws SQLException {
        if (this.initialized) {
            return getReadWriteConnection(str, str2);
        }
        throw new SQLException(getClass().getSimpleName() + ".initialize() was not called");
    }

    public DatabaseConnection getReadWriteConnection(String str, String str2) throws SQLException {
        if (this.initialized) {
            DatabaseConnection savedConnection = getSavedConnection();
            return savedConnection != null ? savedConnection : new JdbcDatabaseConnection(this.dataSource.getConnection(str, str2));
        }
        throw new SQLException(getClass().getSimpleName() + ".initialize() was not called");
    }

    public DataSourceConnectionSource(DataSource dataSource, DatabaseType databaseType) throws SQLException {
        this.dataSource = dataSource;
        this.databaseType = databaseType;
        initialize();
    }

    @Deprecated
    public void setUsesTransactions(boolean z11) {
    }
}
