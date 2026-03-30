package com.j256.ormlite.misc;

import com.j256.ormlite.db.DatabaseType;
import com.j256.ormlite.logger.Logger;
import com.j256.ormlite.logger.LoggerFactory;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.support.DatabaseConnection;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class TransactionManager {
    private static final String SAVE_POINT_PREFIX = "ORMLITE";
    private static final Logger logger = LoggerFactory.getLogger((Class<?>) TransactionManager.class);
    private static AtomicInteger savePointCounter = new AtomicInteger();
    private ConnectionSource connectionSource;

    public TransactionManager() {
    }

    private static void commit(DatabaseConnection databaseConnection, Savepoint savepoint) throws SQLException {
        String savepointName = savepoint == null ? null : savepoint.getSavepointName();
        databaseConnection.commit(savepoint);
        if (savepointName == null) {
            logger.debug("committed savePoint transaction");
        } else {
            logger.debug("committed savePoint transaction {}", savepointName);
        }
    }

    private static void rollBack(DatabaseConnection databaseConnection, Savepoint savepoint) throws SQLException {
        String savepointName = savepoint == null ? null : savepoint.getSavepointName();
        databaseConnection.rollback(savepoint);
        if (savepointName == null) {
            logger.debug("rolled back savePoint transaction");
        } else {
            logger.debug("rolled back savePoint transaction {}", savepointName);
        }
    }

    public <T> T callInTransaction(Callable<T> callable) throws SQLException {
        return (T) callInTransaction(this.connectionSource, callable);
    }

    public void initialize() {
        if (this.connectionSource != null) {
            return;
        }
        throw new IllegalStateException("dataSource was not set on " + getClass().getSimpleName());
    }

    public void setConnectionSource(ConnectionSource connectionSource) {
        this.connectionSource = connectionSource;
    }

    public TransactionManager(ConnectionSource connectionSource) {
        this.connectionSource = connectionSource;
        initialize();
    }

    public static <T> T callInTransaction(ConnectionSource connectionSource, Callable<T> callable) throws SQLException {
        DatabaseConnection readWriteConnection = connectionSource.getReadWriteConnection();
        try {
            return (T) callInTransaction(readWriteConnection, connectionSource.saveSpecialConnection(readWriteConnection), connectionSource.getDatabaseType(), callable);
        } finally {
            connectionSource.clearSpecialConnection(readWriteConnection);
            connectionSource.releaseConnection(readWriteConnection);
        }
    }

    public static <T> T callInTransaction(DatabaseConnection databaseConnection, DatabaseType databaseType, Callable<T> callable) throws SQLException {
        return (T) callInTransaction(databaseConnection, false, databaseType, callable);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #5 {all -> 0x0098, blocks: (B:4:0x0008, B:8:0x0012, B:10:0x0018, B:17:0x002f, B:19:0x004c, B:20:0x0054), top: B:52:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: all -> 0x0098, TryCatch #5 {all -> 0x0098, blocks: (B:4:0x0008, B:8:0x0012, B:10:0x0018, B:17:0x002f, B:19:0x004c, B:20:0x0054), top: B:52:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #5 {all -> 0x0098, blocks: (B:4:0x0008, B:8:0x0012, B:10:0x0018, B:17:0x002f, B:19:0x004c, B:20:0x0054), top: B:52:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[Catch: all -> 0x0075, Exception -> 0x0078, SQLException -> 0x008b, TRY_LEAVE, TryCatch #7 {SQLException -> 0x008b, Exception -> 0x0078, blocks: (B:22:0x0061, B:24:0x0067), top: B:49:0x0061, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T callInTransaction(com.j256.ormlite.support.DatabaseConnection r6, boolean r7, com.j256.ormlite.db.DatabaseType r8, java.util.concurrent.Callable<T> r9) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "after commit exception, rolling back to save-point also threw exception"
            java.lang.String r1 = "restored auto-commit to true"
            r2 = 1
            r3 = 0
            if (r7 != 0) goto L12
            boolean r7 = r8.isNestedSavePointsSupported()     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto Lf
            goto L12
        Lf:
            r7 = 0
            r8 = r3
            goto L61
        L12:
            boolean r7 = r6.isAutoCommitSupported()     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto L2f
            boolean r7 = r6.isAutoCommit()     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto L2e
            r6.setAutoCommit(r3)     // Catch: java.lang.Throwable -> L29
            com.j256.ormlite.logger.Logger r8 = com.j256.ormlite.misc.TransactionManager.logger     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = "had to set auto-commit to false"
            r8.debug(r3)     // Catch: java.lang.Throwable -> L29
            goto L2e
        L29:
            r8 = move-exception
            r3 = r7
            r7 = r8
            goto L99
        L2e:
            r3 = r7
        L2f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
            r7.<init>()     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = "ORMLITE"
            r7.append(r8)     // Catch: java.lang.Throwable -> L98
            java.util.concurrent.atomic.AtomicInteger r8 = com.j256.ormlite.misc.TransactionManager.savePointCounter     // Catch: java.lang.Throwable -> L98
            int r8 = r8.incrementAndGet()     // Catch: java.lang.Throwable -> L98
            r7.append(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L98
            java.sql.Savepoint r7 = r6.setSavePoint(r7)     // Catch: java.lang.Throwable -> L98
            if (r7 != 0) goto L54
            com.j256.ormlite.logger.Logger r8 = com.j256.ormlite.misc.TransactionManager.logger     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = "started savePoint transaction"
            r8.debug(r4)     // Catch: java.lang.Throwable -> L98
            goto L5f
        L54:
            com.j256.ormlite.logger.Logger r8 = com.j256.ormlite.misc.TransactionManager.logger     // Catch: java.lang.Throwable -> L98
            java.lang.String r4 = "started savePoint transaction {}"
            java.lang.String r5 = r7.getSavepointName()     // Catch: java.lang.Throwable -> L98
            r8.debug(r4, r5)     // Catch: java.lang.Throwable -> L98
        L5f:
            r8 = r3
            r3 = r2
        L61:
            java.lang.Object r9 = r9.call()     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78 java.sql.SQLException -> L8b
            if (r3 == 0) goto L6a
            commit(r6, r7)     // Catch: java.lang.Throwable -> L75 java.lang.Exception -> L78 java.sql.SQLException -> L8b
        L6a:
            if (r8 == 0) goto L74
            r6.setAutoCommit(r2)
            com.j256.ormlite.logger.Logger r6 = com.j256.ormlite.misc.TransactionManager.logger
            r6.debug(r1)
        L74:
            return r9
        L75:
            r7 = move-exception
            r3 = r8
            goto L99
        L78:
            r9 = move-exception
            if (r3 == 0) goto L84
            rollBack(r6, r7)     // Catch: java.lang.Throwable -> L75 java.sql.SQLException -> L7f
            goto L84
        L7f:
            com.j256.ormlite.logger.Logger r7 = com.j256.ormlite.misc.TransactionManager.logger     // Catch: java.lang.Throwable -> L75
            r7.error(r9, r0)     // Catch: java.lang.Throwable -> L75
        L84:
            java.lang.String r7 = "Transaction callable threw non-SQL exception"
            java.sql.SQLException r7 = com.j256.ormlite.misc.SqlExceptionUtil.create(r7, r9)     // Catch: java.lang.Throwable -> L75
            throw r7     // Catch: java.lang.Throwable -> L75
        L8b:
            r9 = move-exception
            if (r3 == 0) goto L97
            rollBack(r6, r7)     // Catch: java.lang.Throwable -> L75 java.sql.SQLException -> L92
            goto L97
        L92:
            com.j256.ormlite.logger.Logger r7 = com.j256.ormlite.misc.TransactionManager.logger     // Catch: java.lang.Throwable -> L75
            r7.error(r9, r0)     // Catch: java.lang.Throwable -> L75
        L97:
            throw r9     // Catch: java.lang.Throwable -> L75
        L98:
            r7 = move-exception
        L99:
            if (r3 == 0) goto La3
            r6.setAutoCommit(r2)
            com.j256.ormlite.logger.Logger r6 = com.j256.ormlite.misc.TransactionManager.logger
            r6.debug(r1)
        La3:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.j256.ormlite.misc.TransactionManager.callInTransaction(com.j256.ormlite.support.DatabaseConnection, boolean, com.j256.ormlite.db.DatabaseType, java.util.concurrent.Callable):java.lang.Object");
    }
}
