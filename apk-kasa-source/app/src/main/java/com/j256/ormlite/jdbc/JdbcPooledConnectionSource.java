package com.j256.ormlite.jdbc;

import androidx.core.location.LocationRequestCompat;
import androidx.work.WorkRequest;
import com.j256.ormlite.db.DatabaseType;
import com.j256.ormlite.logger.Log;
import com.j256.ormlite.logger.Logger;
import com.j256.ormlite.logger.LoggerFactory;
import com.j256.ormlite.support.DatabaseConnection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class JdbcPooledConnectionSource extends JdbcConnectionSource {
    private static final int CHECK_CONNECTIONS_EVERY_MILLIS = 30000;
    private static final int DEFAULT_MAX_CONNECTIONS_FREE = 5;
    private static final int DEFAULT_MAX_CONNECTION_AGE_MILLIS = 3600000;
    private static Logger logger = LoggerFactory.getLogger((Class<?>) JdbcPooledConnectionSource.class);
    private long checkConnectionsEveryMillis;
    private int closeCount;
    private List<ConnectionMetaData> connFreeList;
    protected final Map<DatabaseConnection, ConnectionMetaData> connectionMap;
    private volatile boolean isOpen;
    private final Object lock;
    private long maxConnectionAgeMillis;
    private int maxConnectionsFree;
    private int maxEverUsed;
    private int openCount;
    private String pingStatment;
    private int releaseCount;
    private boolean testBeforeGetFromPool;
    private int testLoopCount;
    private ConnectionTester tester;

    protected static class ConnectionMetaData {
        public final DatabaseConnection connection;
        private final long expiresMillis;
        private long lastUsed;

        public ConnectionMetaData(DatabaseConnection databaseConnection, long j11) {
            this.connection = databaseConnection;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j11 > LocationRequestCompat.PASSIVE_INTERVAL - jCurrentTimeMillis) {
                this.expiresMillis = LocationRequestCompat.PASSIVE_INTERVAL;
            } else {
                this.expiresMillis = j11 + jCurrentTimeMillis;
            }
            this.lastUsed = jCurrentTimeMillis;
        }

        public long getLastUsed() {
            return this.lastUsed;
        }

        public boolean isExpired(long j11) {
            return this.expiresMillis <= j11;
        }

        public void noteUsed() {
            this.lastUsed = System.currentTimeMillis();
        }

        public String toString() {
            return "#" + hashCode();
        }
    }

    private class ConnectionTester extends Thread {
        private Set<ConnectionMetaData> testedSet;

        private ConnectionTester() {
            this.testedSet = new HashSet();
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
        
            if (r9.this$0.testConnection(r5) == false) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
        
            r9.testedSet.add(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
        
            r4 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private boolean testConnections() {
            /*
                r9 = this;
                java.util.Set<com.j256.ormlite.jdbc.JdbcPooledConnectionSource$ConnectionMetaData> r0 = r9.testedSet
                r0.clear()
                long r0 = java.lang.System.currentTimeMillis()
                r2 = 0
                r3 = 0
                r5 = r2
                r4 = r3
            Ld:
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r6 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$208(r6)
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r6 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this
                java.lang.Object r6 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$300(r6)
                monitor-enter(r6)
                if (r4 == 0) goto L24
                if (r5 == 0) goto L23
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r4 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                r4.closeConnectionQuietly(r5)     // Catch: java.lang.Throwable -> L89
                r5 = r2
            L23:
                r4 = r3
            L24:
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r7 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                java.util.List r7 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$400(r7)     // Catch: java.lang.Throwable -> L89
                if (r7 != 0) goto L2e
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L89
                return r3
            L2e:
                if (r5 == 0) goto L39
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r7 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                java.util.List r7 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$400(r7)     // Catch: java.lang.Throwable -> L89
                r7.add(r5)     // Catch: java.lang.Throwable -> L89
            L39:
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r5 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                java.util.List r5 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$400(r5)     // Catch: java.lang.Throwable -> L89
                boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L89
                r7 = 1
                if (r5 == 0) goto L48
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L89
                return r7
            L48:
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r5 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                java.util.List r5 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$400(r5)     // Catch: java.lang.Throwable -> L89
                java.lang.Object r5 = r5.get(r3)     // Catch: java.lang.Throwable -> L89
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource$ConnectionMetaData r5 = (com.j256.ormlite.jdbc.JdbcPooledConnectionSource.ConnectionMetaData) r5     // Catch: java.lang.Throwable -> L89
                java.util.Set<com.j256.ormlite.jdbc.JdbcPooledConnectionSource$ConnectionMetaData> r8 = r9.testedSet     // Catch: java.lang.Throwable -> L89
                boolean r5 = r8.contains(r5)     // Catch: java.lang.Throwable -> L89
                if (r5 == 0) goto L5e
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L89
                return r7
            L5e:
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r5 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                java.util.List r5 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.access$400(r5)     // Catch: java.lang.Throwable -> L89
                java.lang.Object r5 = r5.remove(r3)     // Catch: java.lang.Throwable -> L89
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource$ConnectionMetaData r5 = (com.j256.ormlite.jdbc.JdbcPooledConnectionSource.ConnectionMetaData) r5     // Catch: java.lang.Throwable -> L89
                boolean r8 = r5.isExpired(r0)     // Catch: java.lang.Throwable -> L89
                if (r8 == 0) goto L78
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r7 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this     // Catch: java.lang.Throwable -> L89
                r7.closeConnectionQuietly(r5)     // Catch: java.lang.Throwable -> L89
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L89
                r5 = r2
                goto Ld
            L78:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L89
                com.j256.ormlite.jdbc.JdbcPooledConnectionSource r6 = com.j256.ormlite.jdbc.JdbcPooledConnectionSource.this
                boolean r6 = r6.testConnection(r5)
                if (r6 == 0) goto L87
                java.util.Set<com.j256.ormlite.jdbc.JdbcPooledConnectionSource$ConnectionMetaData> r6 = r9.testedSet
                r6.add(r5)
                goto Ld
            L87:
                r4 = r7
                goto Ld
            L89:
                r0 = move-exception
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L89
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.j256.ormlite.jdbc.JdbcPooledConnectionSource.ConnectionTester.testConnections():boolean");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (JdbcPooledConnectionSource.this.checkConnectionsEveryMillis > 0) {
                try {
                    Thread.sleep(JdbcPooledConnectionSource.this.checkConnectionsEveryMillis);
                    if (!testConnections()) {
                        return;
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public JdbcPooledConnectionSource() {
        this.maxConnectionsFree = 5;
        this.maxConnectionAgeMillis = 3600000L;
        this.connFreeList = new ArrayList();
        this.connectionMap = new HashMap();
        this.lock = new Object();
        this.tester = null;
        this.openCount = 0;
        this.releaseCount = 0;
        this.closeCount = 0;
        this.maxEverUsed = 0;
        this.testLoopCount = 0;
        this.checkConnectionsEveryMillis = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        this.testBeforeGetFromPool = false;
        this.isOpen = true;
    }

    static /* synthetic */ int access$208(JdbcPooledConnectionSource jdbcPooledConnectionSource) {
        int i11 = jdbcPooledConnectionSource.testLoopCount;
        jdbcPooledConnectionSource.testLoopCount = i11 + 1;
        return i11;
    }

    private void checkInitializedIllegalStateException() {
        if (this.initialized) {
            return;
        }
        throw new IllegalStateException(getClass().getSimpleName() + " was not initialized properly");
    }

    private void checkInitializedSqlException() throws SQLException {
        if (this.initialized) {
            return;
        }
        throw new SQLException(getClass().getSimpleName() + " was not initialized properly");
    }

    private ConnectionMetaData getFreeConnection() {
        synchronized (this.lock) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (this.connFreeList.size() > 0) {
                ConnectionMetaData connectionMetaDataRemove = this.connFreeList.remove(0);
                if (!connectionMetaDataRemove.isExpired(jCurrentTimeMillis)) {
                    connectionMetaDataRemove.noteUsed();
                    return connectionMetaDataRemove;
                }
                closeConnectionQuietly(connectionMetaDataRemove);
            }
            return null;
        }
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void clearSpecialConnection(DatabaseConnection databaseConnection) {
        checkInitializedIllegalStateException();
        boolean zClearSpecial = clearSpecial(databaseConnection, logger);
        if (logger.isLevelEnabled(Log.Level.DEBUG)) {
            ConnectionMetaData connectionMetaData = this.connectionMap.get(databaseConnection);
            if (zClearSpecial) {
                logger.debug("cleared special connection {}", connectionMetaData);
            } else {
                logger.debug("special connection {} not saved", connectionMetaData);
            }
        }
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void close() throws SQLException {
        checkInitializedSqlException();
        logger.debug("closing");
        synchronized (this.lock) {
            Iterator<ConnectionMetaData> it = this.connFreeList.iterator();
            while (it.hasNext()) {
                closeConnectionQuietly(it.next());
            }
            this.connFreeList.clear();
            this.connFreeList = null;
            this.connectionMap.clear();
            this.isOpen = false;
        }
    }

    protected void closeConnection(DatabaseConnection databaseConnection) throws SQLException {
        ConnectionMetaData connectionMetaDataRemove = this.connectionMap.remove(databaseConnection);
        databaseConnection.close();
        logger.debug("closed connection {}", connectionMetaDataRemove);
        this.closeCount++;
    }

    protected void closeConnectionQuietly(ConnectionMetaData connectionMetaData) {
        try {
            closeConnection(connectionMetaData.connection);
        } catch (SQLException unused) {
        }
    }

    public int getCloseCount() {
        return this.closeCount;
    }

    public int getCurrentConnectionsFree() {
        int size;
        synchronized (this.lock) {
            size = this.connFreeList.size();
        }
        return size;
    }

    public int getCurrentConnectionsManaged() {
        int size;
        synchronized (this.lock) {
            size = this.connectionMap.size();
        }
        return size;
    }

    public int getMaxConnectionsEverUsed() {
        return this.maxEverUsed;
    }

    public int getOpenCount() {
        return this.openCount;
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public DatabaseConnection getReadOnlyConnection() throws SQLException {
        return getReadWriteConnection();
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public DatabaseConnection getReadWriteConnection() throws SQLException {
        checkInitializedSqlException();
        DatabaseConnection savedConnection = getSavedConnection();
        if (savedConnection != null) {
            return savedConnection;
        }
        synchronized (this.lock) {
            while (this.connFreeList.size() > 0) {
                ConnectionMetaData freeConnection = getFreeConnection();
                if (freeConnection != null) {
                    if (!this.testBeforeGetFromPool || testConnection(freeConnection)) {
                        logger.debug("reusing connection {}", freeConnection);
                        return freeConnection.connection;
                    }
                    closeConnectionQuietly(freeConnection);
                }
            }
            DatabaseConnection databaseConnectionMakeConnection = makeConnection(logger);
            this.openCount++;
            this.connectionMap.put(databaseConnectionMakeConnection, new ConnectionMetaData(databaseConnectionMakeConnection, this.maxConnectionAgeMillis));
            int size = this.connectionMap.size();
            if (size > this.maxEverUsed) {
                this.maxEverUsed = size;
            }
            return databaseConnectionMakeConnection;
        }
    }

    public int getReleaseCount() {
        return this.releaseCount;
    }

    public int getTestLoopCount() {
        return this.testLoopCount;
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource
    public void initialize() throws SQLException {
        super.initialize();
        this.pingStatment = this.databaseType.getPingStatement();
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public boolean isOpen() {
        return this.isOpen;
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public void releaseConnection(DatabaseConnection databaseConnection) throws SQLException {
        checkInitializedSqlException();
        if (isSavedConnection(databaseConnection)) {
            return;
        }
        boolean zIsClosed = databaseConnection.isClosed();
        if (!zIsClosed && !databaseConnection.isAutoCommit()) {
            databaseConnection.rollback(null);
            databaseConnection.setAutoCommit(true);
        }
        synchronized (this.lock) {
            this.releaseCount++;
            if (zIsClosed) {
                ConnectionMetaData connectionMetaDataRemove = this.connectionMap.remove(databaseConnection);
                if (connectionMetaDataRemove == null) {
                    logger.debug("dropping already closed unknown connection {}", databaseConnection);
                } else {
                    logger.debug("dropping already closed connection {}", connectionMetaDataRemove);
                }
                return;
            }
            if (this.connFreeList == null) {
                closeConnection(databaseConnection);
                return;
            }
            ConnectionMetaData connectionMetaData = this.connectionMap.get(databaseConnection);
            if (connectionMetaData == null) {
                logger.error("should have found connection {} in the map", databaseConnection);
                closeConnection(databaseConnection);
            } else {
                connectionMetaData.noteUsed();
                this.connFreeList.add(connectionMetaData);
                logger.debug("cache released connection {}", connectionMetaData);
                if (this.connFreeList.size() > this.maxConnectionsFree) {
                    ConnectionMetaData connectionMetaDataRemove2 = this.connFreeList.remove(0);
                    logger.debug("cache too full, closing connection {}", connectionMetaDataRemove2);
                    closeConnection(connectionMetaDataRemove2.connection);
                }
                if (this.checkConnectionsEveryMillis > 0 && this.tester == null) {
                    ConnectionTester connectionTester = new ConnectionTester();
                    this.tester = connectionTester;
                    connectionTester.setName(getClass().getSimpleName() + " connection tester");
                    this.tester.setDaemon(true);
                    this.tester.start();
                }
            }
        }
    }

    @Override // com.j256.ormlite.jdbc.JdbcConnectionSource, com.j256.ormlite.support.BaseConnectionSource, com.j256.ormlite.support.ConnectionSource
    public boolean saveSpecialConnection(DatabaseConnection databaseConnection) throws SQLException {
        checkInitializedIllegalStateException();
        boolean zSaveSpecial = saveSpecial(databaseConnection);
        if (logger.isLevelEnabled(Log.Level.DEBUG)) {
            logger.debug("saved special connection {}", this.connectionMap.get(databaseConnection));
        }
        return zSaveSpecial;
    }

    public void setCheckConnectionsEveryMillis(long j11) {
        this.checkConnectionsEveryMillis = j11;
    }

    public void setMaxConnectionAgeMillis(long j11) {
        this.maxConnectionAgeMillis = j11;
    }

    public void setMaxConnectionsFree(int i11) {
        this.maxConnectionsFree = i11;
    }

    public void setTestBeforeGet(boolean z11) {
        this.testBeforeGetFromPool = z11;
    }

    protected boolean testConnection(ConnectionMetaData connectionMetaData) {
        try {
            logger.debug("tested connection {}, got {}", connectionMetaData, Long.valueOf(connectionMetaData.connection.queryForLong(this.pingStatment)));
            return true;
        } catch (Exception e11) {
            logger.debug(e11, "testing connection {} threw exception: {}", connectionMetaData, e11);
            return false;
        }
    }

    public JdbcPooledConnectionSource(String str) throws SQLException {
        this(str, null, null, null);
    }

    public JdbcPooledConnectionSource(String str, DatabaseType databaseType) throws SQLException {
        this(str, null, null, databaseType);
    }

    public JdbcPooledConnectionSource(String str, String str2, String str3) throws SQLException {
        this(str, str2, str3, null);
    }

    public JdbcPooledConnectionSource(String str, String str2, String str3, DatabaseType databaseType) throws SQLException {
        super(str, str2, str3, databaseType);
        this.maxConnectionsFree = 5;
        this.maxConnectionAgeMillis = 3600000L;
        this.connFreeList = new ArrayList();
        this.connectionMap = new HashMap();
        this.lock = new Object();
        this.tester = null;
        this.openCount = 0;
        this.releaseCount = 0;
        this.closeCount = 0;
        this.maxEverUsed = 0;
        this.testLoopCount = 0;
        this.checkConnectionsEveryMillis = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        this.testBeforeGetFromPool = false;
        this.isOpen = true;
    }

    @Deprecated
    public void setUsesTransactions(boolean z11) {
    }
}
