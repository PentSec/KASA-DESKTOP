package org.greenrobot.greendao;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.identityscope.IdentityScope;
import org.greenrobot.greendao.identityscope.IdentityScopeLong;
import org.greenrobot.greendao.internal.DaoConfig;
import org.greenrobot.greendao.internal.TableStatements;
import org.greenrobot.greendao.query.Query;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.rx.RxDao;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractDao<T, K> {
    protected final DaoConfig config;

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    protected final Database f85507db;
    protected final IdentityScope<K, T> identityScope;
    protected final IdentityScopeLong<T> identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile RxDao<T, K> rxDao;
    private volatile RxDao<T, K> rxDaoPlain;
    protected final AbstractDaoSession session;
    protected final TableStatements statements;

    public AbstractDao(DaoConfig daoConfig) {
        this(daoConfig, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteByKeyInsideSynchronized(K k11, DatabaseStatement databaseStatement) {
        if (k11 instanceof Long) {
            databaseStatement.bindLong(1, ((Long) k11).longValue());
        } else {
            if (k11 == 0) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            databaseStatement.bindString(1, k11.toString());
        }
        databaseStatement.execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:10:0x001f, B:11:0x0023, B:13:0x0029, B:15:0x0036, B:19:0x003e, B:20:0x0042, B:22:0x0048, B:24:0x0051), top: B:48:0x001f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[Catch: all -> 0x0079, Merged into TryCatch #2 {all -> 0x007c, blocks: (B:3:0x000e, B:34:0x0065, B:36:0x006c, B:38:0x0070, B:43:0x007b, B:4:0x000f, B:6:0x0013, B:30:0x005d, B:32:0x0061, B:33:0x0064, B:26:0x0055, B:28:0x0059, B:29:0x005c, B:10:0x001f, B:11:0x0023, B:13:0x0029, B:15:0x0036, B:19:0x003e, B:20:0x0042, B:22:0x0048, B:24:0x0051), top: B:50:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void deleteInTxInternal(java.lang.Iterable<T> r4, java.lang.Iterable<K> r5) {
        /*
            r3 = this;
            r3.assertSinglePk()
            org.greenrobot.greendao.internal.TableStatements r0 = r3.statements
            org.greenrobot.greendao.database.DatabaseStatement r0 = r0.getDeleteStatement()
            org.greenrobot.greendao.database.Database r1 = r3.f85507db
            r1.beginTransaction()
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L7c
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r1 = r3.identityScope     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L1c
            r1.lock()     // Catch: java.lang.Throwable -> L79
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L79
            r1.<init>()     // Catch: java.lang.Throwable -> L79
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r4 == 0) goto L3c
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L3a
        L23:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r2 = r3.getKeyVerified(r2)     // Catch: java.lang.Throwable -> L3a
            r3.deleteByKeyInsideSynchronized(r2, r0)     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L23
            r1.add(r2)     // Catch: java.lang.Throwable -> L3a
            goto L23
        L3a:
            r4 = move-exception
            goto L55
        L3c:
            if (r5 == 0) goto L5d
            java.util.Iterator r4 = r5.iterator()     // Catch: java.lang.Throwable -> L3a
        L42:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L5d
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L3a
            r3.deleteByKeyInsideSynchronized(r5, r0)     // Catch: java.lang.Throwable -> L3a
            if (r1 == 0) goto L42
            r1.add(r5)     // Catch: java.lang.Throwable -> L3a
            goto L42
        L55:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r3.identityScope     // Catch: java.lang.Throwable -> L79
            if (r5 == 0) goto L5c
            r5.unlock()     // Catch: java.lang.Throwable -> L79
        L5c:
            throw r4     // Catch: java.lang.Throwable -> L79
        L5d:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r4 = r3.identityScope     // Catch: java.lang.Throwable -> L79
            if (r4 == 0) goto L64
            r4.unlock()     // Catch: java.lang.Throwable -> L79
        L64:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            org.greenrobot.greendao.database.Database r4 = r3.f85507db     // Catch: java.lang.Throwable -> L7c
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L73
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r4 = r3.identityScope     // Catch: java.lang.Throwable -> L7c
            if (r4 == 0) goto L73
            r4.remove(r1)     // Catch: java.lang.Throwable -> L7c
        L73:
            org.greenrobot.greendao.database.Database r4 = r3.f85507db
            r4.endTransaction()
            return
        L79:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            throw r4     // Catch: java.lang.Throwable -> L7c
        L7c:
            r4 = move-exception
            org.greenrobot.greendao.database.Database r5 = r3.f85507db
            r5.endTransaction()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.deleteInTxInternal(java.lang.Iterable, java.lang.Iterable):void");
    }

    private long executeInsert(T t11, DatabaseStatement databaseStatement, boolean z11) {
        long jInsertInsideTx;
        if (this.f85507db.isDbLockedByCurrentThread()) {
            jInsertInsideTx = insertInsideTx(t11, databaseStatement);
        } else {
            this.f85507db.beginTransaction();
            try {
                jInsertInsideTx = insertInsideTx(t11, databaseStatement);
                this.f85507db.setTransactionSuccessful();
            } finally {
                this.f85507db.endTransaction();
            }
        }
        if (z11) {
            updateKeyAfterInsertAndAttach(t11, jInsertInsideTx, true);
        }
        return jInsertInsideTx;
    }

    private void executeInsertInTx(DatabaseStatement databaseStatement, Iterable<T> iterable, boolean z11) {
        this.f85507db.beginTransaction();
        try {
            synchronized (databaseStatement) {
                IdentityScope<K, T> identityScope = this.identityScope;
                if (identityScope != null) {
                    identityScope.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) databaseStatement.getRawStatement();
                        for (T t11 : iterable) {
                            bindValues(sQLiteStatement, t11);
                            if (z11) {
                                updateKeyAfterInsertAndAttach(t11, sQLiteStatement.executeInsert(), false);
                            } else {
                                sQLiteStatement.execute();
                            }
                        }
                    } else {
                        for (T t12 : iterable) {
                            bindValues(databaseStatement, t12);
                            if (z11) {
                                updateKeyAfterInsertAndAttach(t12, databaseStatement.executeInsert(), false);
                            } else {
                                databaseStatement.execute();
                            }
                        }
                    }
                } finally {
                    IdentityScope<K, T> identityScope2 = this.identityScope;
                    if (identityScope2 != null) {
                        identityScope2.unlock();
                    }
                }
            }
            this.f85507db.setTransactionSuccessful();
        } finally {
            this.f85507db.endTransaction();
        }
    }

    private long insertInsideTx(T t11, DatabaseStatement databaseStatement) {
        synchronized (databaseStatement) {
            if (!this.isStandardSQLite) {
                bindValues(databaseStatement, t11);
                return databaseStatement.executeInsert();
            }
            SQLiteStatement sQLiteStatement = (SQLiteStatement) databaseStatement.getRawStatement();
            bindValues(sQLiteStatement, t11);
            return sQLiteStatement.executeInsert();
        }
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i11 = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            int i12 = i11 + 1;
            if (i12 >= startPosition) {
                CursorWindow cursorWindowMoveToNextUnlocked = moveToNextUnlocked(cursor);
                if (cursorWindowMoveToNextUnlocked == null) {
                    return;
                } else {
                    startPosition = cursorWindowMoveToNextUnlocked.getStartPosition() + cursorWindowMoveToNextUnlocked.getNumRows();
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i11 = i12 + 1;
        }
    }

    private CursorWindow moveToNextUnlocked(Cursor cursor) {
        this.identityScope.unlock();
        try {
            if (cursor.moveToNext()) {
                return ((CrossProcessCursor) cursor).getWindow();
            }
            this.identityScope.lock();
            return null;
        } finally {
            this.identityScope.lock();
        }
    }

    protected void assertSinglePk() {
        if (this.config.pkColumns.length == 1) {
            return;
        }
        throw new DaoException(this + " (" + this.config.tablename + ") does not have a single-column primary key");
    }

    protected void attachEntity(T t11) {
    }

    protected abstract void bindValues(SQLiteStatement sQLiteStatement, T t11);

    protected abstract void bindValues(DatabaseStatement databaseStatement, T t11);

    public long count() {
        return this.statements.getCountStatement().simpleQueryForLong();
    }

    public void delete(T t11) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t11));
    }

    public void deleteAll() {
        this.f85507db.execSQL("DELETE FROM '" + this.config.tablename + "'");
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.clear();
        }
    }

    public void deleteByKey(K k11) {
        assertSinglePk();
        DatabaseStatement deleteStatement = this.statements.getDeleteStatement();
        if (this.f85507db.isDbLockedByCurrentThread()) {
            synchronized (deleteStatement) {
                deleteByKeyInsideSynchronized(k11, deleteStatement);
            }
        } else {
            this.f85507db.beginTransaction();
            try {
                synchronized (deleteStatement) {
                    deleteByKeyInsideSynchronized(k11, deleteStatement);
                }
                this.f85507db.setTransactionSuccessful();
            } finally {
                this.f85507db.endTransaction();
            }
        }
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.remove(k11);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public boolean detach(T t11) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.detach(getKeyVerified(t11), t11);
    }

    public void detachAll() {
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope != null) {
            identityScope.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.allColumns;
    }

    public Database getDatabase() {
        return this.f85507db;
    }

    protected abstract K getKey(T t11);

    protected K getKeyVerified(T t11) {
        K key = getKey(t11);
        if (key != null) {
            return key;
        }
        if (t11 == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.nonPkColumns;
    }

    public String[] getPkColumns() {
        return this.config.pkColumns;
    }

    public Property getPkProperty() {
        return this.config.pkProperty;
    }

    public Property[] getProperties() {
        return this.config.properties;
    }

    public AbstractDaoSession getSession() {
        return this.session;
    }

    TableStatements getStatements() {
        return this.config.statements;
    }

    public String getTablename() {
        return this.config.tablename;
    }

    protected abstract boolean hasKey(T t11);

    public long insert(T t11) {
        return executeInsert(t11, this.statements.getInsertStatement(), true);
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public long insertOrReplace(T t11) {
        return executeInsert(t11, this.statements.getInsertOrReplaceStatement(), true);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z11) {
        executeInsertInTx(this.statements.getInsertOrReplaceStatement(), iterable, z11);
    }

    public long insertWithoutSettingPk(T t11) {
        return executeInsert(t11, this.statements.getInsertOrReplaceStatement(), false);
    }

    protected abstract boolean isEntityUpdateable();

    public T load(K k11) {
        T t11;
        assertSinglePk();
        if (k11 == null) {
            return null;
        }
        IdentityScope<K, T> identityScope = this.identityScope;
        return (identityScope == null || (t11 = identityScope.get(k11)) == null) ? loadUniqueAndCloseCursor(this.f85507db.rawQuery(this.statements.getSelectByKey(), new String[]{k11.toString()})) : t11;
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.f85507db.rawQuery(this.statements.getSelectAll(), null));
    }

    protected List<T> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.util.List<T> loadAllFromCursor(android.database.Cursor r7) {
        /*
            r6 = this;
            int r0 = r7.getCount()
            if (r0 != 0) goto Lc
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        Lc:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            boolean r2 = r7 instanceof android.database.CrossProcessCursor
            r3 = 0
            if (r2 == 0) goto L4d
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L4e
            int r4 = r2.getNumRows()
            if (r4 != r0) goto L2c
            org.greenrobot.greendao.internal.FastCursor r7 = new org.greenrobot.greendao.internal.FastCursor
            r7.<init>(r2)
            r4 = 1
            goto L4f
        L2c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Window vs. result size: "
            r4.append(r5)
            int r5 = r2.getNumRows()
            r4.append(r5)
            java.lang.String r5 = "/"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            org.greenrobot.greendao.DaoLog.d(r4)
            goto L4e
        L4d:
            r2 = 0
        L4e:
            r4 = r3
        L4f:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L8b
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r6.identityScope
            if (r5 == 0) goto L61
            r5.lock()
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r5 = r6.identityScope
            r5.reserveRoom(r0)
        L61:
            if (r4 != 0) goto L6d
            if (r2 == 0) goto L6d
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r6.identityScope     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L6d
            r6.loadAllUnlockOnWindowBounds(r7, r2, r1)     // Catch: java.lang.Throwable -> L82
            goto L7a
        L6d:
            java.lang.Object r0 = r6.loadCurrent(r7, r3, r3)     // Catch: java.lang.Throwable -> L82
            r1.add(r0)     // Catch: java.lang.Throwable -> L82
            boolean r0 = r7.moveToNext()     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L6d
        L7a:
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r7 = r6.identityScope
            if (r7 == 0) goto L8b
            r7.unlock()
            goto L8b
        L82:
            r7 = move-exception
            org.greenrobot.greendao.identityscope.IdentityScope<K, T> r0 = r6.identityScope
            if (r0 == 0) goto L8a
            r0.unlock()
        L8a:
            throw r7
        L8b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.AbstractDao.loadAllFromCursor(android.database.Cursor):java.util.List");
    }

    public T loadByRowId(long j11) {
        return loadUniqueAndCloseCursor(this.f85507db.rawQuery(this.statements.getSelectByRowId(), new String[]{Long.toString(j11)}));
    }

    protected final T loadCurrent(Cursor cursor, int i11, boolean z11) {
        if (this.identityScopeLong != null) {
            if (i11 != 0 && cursor.isNull(this.pkOrdinal + i11)) {
                return null;
            }
            long j11 = cursor.getLong(this.pkOrdinal + i11);
            IdentityScopeLong<T> identityScopeLong = this.identityScopeLong;
            T t11 = z11 ? identityScopeLong.get2(j11) : identityScopeLong.get2NoLock(j11);
            if (t11 != null) {
                return t11;
            }
            T entity = readEntity(cursor, i11);
            attachEntity(entity);
            if (z11) {
                this.identityScopeLong.put2(j11, entity);
            } else {
                this.identityScopeLong.put2NoLock(j11, entity);
            }
            return entity;
        }
        if (this.identityScope == null) {
            if (i11 != 0 && readKey(cursor, i11) == null) {
                return null;
            }
            T entity2 = readEntity(cursor, i11);
            attachEntity(entity2);
            return entity2;
        }
        K key = readKey(cursor, i11);
        if (i11 != 0 && key == null) {
            return null;
        }
        IdentityScope<K, T> identityScope = this.identityScope;
        T noLock = z11 ? identityScope.get(key) : identityScope.getNoLock(key);
        if (noLock != null) {
            return noLock;
        }
        T entity3 = readEntity(cursor, i11);
        attachEntity(key, entity3, z11);
        return entity3;
    }

    protected final <O> O loadCurrentOther(AbstractDao<O, ?> abstractDao, Cursor cursor, int i11) {
        return abstractDao.loadCurrent(cursor, i11, true);
    }

    protected T loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    protected T loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public QueryBuilder<T> queryBuilder() {
        return QueryBuilder.internalCreate(this);
    }

    public List<T> queryRaw(String str, String... strArr) {
        return loadAllAndCloseCursor(this.f85507db.rawQuery(this.statements.getSelectAll() + str, strArr));
    }

    public Query<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public Query<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        return Query.internalCreate(this, this.statements.getSelectAll() + str, collection.toArray());
    }

    protected abstract T readEntity(Cursor cursor, int i11);

    protected abstract void readEntity(Cursor cursor, T t11, int i11);

    protected abstract K readKey(Cursor cursor, int i11);

    public void refresh(T t11) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t11);
        Cursor cursorRawQuery = this.f85507db.rawQuery(this.statements.getSelectByKey(), new String[]{keyVerified.toString()});
        try {
            if (!cursorRawQuery.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + t11.getClass() + " with key " + keyVerified);
            }
            if (cursorRawQuery.isLast()) {
                readEntity(cursorRawQuery, t11, 0);
                attachEntity(keyVerified, t11, true);
            } else {
                throw new DaoException("Expected unique result, but count was " + cursorRawQuery.getCount());
            }
        } finally {
            cursorRawQuery.close();
        }
    }

    @Experimental
    public RxDao<T, K> rx() {
        if (this.rxDao == null) {
            this.rxDao = new RxDao<>(this, Schedulers.io());
        }
        return this.rxDao;
    }

    @Experimental
    public RxDao<T, K> rxPlain() {
        if (this.rxDaoPlain == null) {
            this.rxDaoPlain = new RxDao<>(this);
        }
        return this.rxDaoPlain;
    }

    public void save(T t11) {
        if (hasKey(t11)) {
            update(t11);
        } else {
            insert(t11);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public void update(T t11) {
        assertSinglePk();
        DatabaseStatement updateStatement = this.statements.getUpdateStatement();
        if (this.f85507db.isDbLockedByCurrentThread()) {
            synchronized (updateStatement) {
                if (this.isStandardSQLite) {
                    updateInsideSynchronized((Object) t11, (SQLiteStatement) updateStatement.getRawStatement(), true);
                } else {
                    updateInsideSynchronized((Object) t11, updateStatement, true);
                }
            }
            return;
        }
        this.f85507db.beginTransaction();
        try {
            synchronized (updateStatement) {
                updateInsideSynchronized((Object) t11, updateStatement, true);
            }
            this.f85507db.setTransactionSuccessful();
        } finally {
            this.f85507db.endTransaction();
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        DatabaseStatement updateStatement = this.statements.getUpdateStatement();
        this.f85507db.beginTransaction();
        try {
            synchronized (updateStatement) {
                IdentityScope<K, T> identityScope = this.identityScope;
                if (identityScope != null) {
                    identityScope.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) updateStatement.getRawStatement();
                        Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            updateInsideSynchronized((Object) it.next(), sQLiteStatement, false);
                        }
                    } else {
                        Iterator<T> it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            updateInsideSynchronized((Object) it2.next(), updateStatement, false);
                        }
                    }
                } finally {
                    IdentityScope<K, T> identityScope2 = this.identityScope;
                    if (identityScope2 != null) {
                        identityScope2.unlock();
                    }
                }
            }
            this.f85507db.setTransactionSuccessful();
        } catch (RuntimeException e11) {
            e = e11;
            try {
                this.f85507db.endTransaction();
            } catch (RuntimeException e12) {
                DaoLog.w("Could not end transaction (rethrowing initial exception)", e12);
                throw e;
            }
        } catch (Throwable th2) {
            try {
                this.f85507db.endTransaction();
                throw th2;
            } catch (RuntimeException e13) {
                throw e13;
            }
        }
        try {
            this.f85507db.endTransaction();
            e = null;
            if (e != null) {
                throw e;
            }
        } catch (RuntimeException e14) {
            throw e14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateInsideSynchronized(T t11, DatabaseStatement databaseStatement, boolean z11) {
        bindValues(databaseStatement, t11);
        int length = this.config.allColumns.length + 1;
        Object key = getKey(t11);
        if (key instanceof Long) {
            databaseStatement.bindLong(length, ((Long) key).longValue());
        } else {
            if (key == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            databaseStatement.bindString(length, key.toString());
        }
        databaseStatement.execute();
        attachEntity(key, t11, z11);
    }

    protected abstract K updateKeyAfterInsert(T t11, long j11);

    protected void updateKeyAfterInsertAndAttach(T t11, long j11, boolean z11) {
        if (j11 != -1) {
            attachEntity(updateKeyAfterInsert(t11, j11), t11, z11);
        } else {
            DaoLog.w("Could not insert row (executeInsert returned -1)");
        }
    }

    public AbstractDao(DaoConfig daoConfig, AbstractDaoSession abstractDaoSession) {
        this.config = daoConfig;
        this.session = abstractDaoSession;
        Database database = daoConfig.f85510db;
        this.f85507db = database;
        this.isStandardSQLite = database.getRawDatabase() instanceof SQLiteDatabase;
        IdentityScopeLong<T> identityScopeLong = (IdentityScope<K, T>) daoConfig.getIdentityScope();
        this.identityScope = identityScopeLong;
        if (identityScopeLong instanceof IdentityScopeLong) {
            this.identityScopeLong = identityScopeLong;
        } else {
            this.identityScopeLong = null;
        }
        this.statements = daoConfig.statements;
        Property property = daoConfig.pkProperty;
        this.pkOrdinal = property != null ? property.ordinal : -1;
    }

    protected final void attachEntity(K k11, T t11, boolean z11) {
        attachEntity(t11);
        IdentityScope<K, T> identityScope = this.identityScope;
        if (identityScope == null || k11 == null) {
            return;
        }
        if (z11) {
            identityScope.put(k11, t11);
        } else {
            identityScope.putNoLock(k11, t11);
        }
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal(null, Arrays.asList(kArr));
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(Arrays.asList(tArr), null);
    }

    public void insertInTx(T... tArr) {
        insertInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public void saveInTx(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            if (hasKey(it.next())) {
                i11++;
            } else {
                i12++;
            }
        }
        if (i11 <= 0 || i12 <= 0) {
            if (i12 > 0) {
                insertInTx(iterable);
                return;
            } else {
                if (i11 > 0) {
                    updateInTx(iterable);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i11);
        ArrayList arrayList2 = new ArrayList(i12);
        for (T t11 : iterable) {
            if (hasKey(t11)) {
                arrayList.add(t11);
            } else {
                arrayList2.add(t11);
            }
        }
        this.f85507db.beginTransaction();
        try {
            updateInTx(arrayList);
            insertInTx(arrayList2);
            this.f85507db.setTransactionSuccessful();
        } finally {
            this.f85507db.endTransaction();
        }
    }

    public void insertInTx(Iterable<T> iterable, boolean z11) {
        executeInsertInTx(this.statements.getInsertStatement(), iterable, z11);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateInsideSynchronized(T t11, SQLiteStatement sQLiteStatement, boolean z11) {
        bindValues(sQLiteStatement, t11);
        int length = this.config.allColumns.length + 1;
        Object key = getKey(t11);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t11, z11);
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }
}
