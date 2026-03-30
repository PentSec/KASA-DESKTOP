package org.greenrobot.greendao.database;

import net.sqlcipher.database.SQLiteStatement;

/* JADX INFO: loaded from: classes8.dex */
public class EncryptedDatabaseStatement implements DatabaseStatement {
    private final SQLiteStatement delegate;

    public EncryptedDatabaseStatement(SQLiteStatement sQLiteStatement) {
        this.delegate = sQLiteStatement;
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void bindBlob(int i11, byte[] bArr) {
        this.delegate.bindBlob(i11, bArr);
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void bindDouble(int i11, double d11) {
        this.delegate.bindDouble(i11, d11);
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void bindLong(int i11, long j11) {
        this.delegate.bindLong(i11, j11);
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void bindNull(int i11) {
        this.delegate.bindNull(i11);
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void bindString(int i11, String str) {
        this.delegate.bindString(i11, str);
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void clearBindings() {
        this.delegate.clearBindings();
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void close() {
        this.delegate.close();
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public void execute() {
        this.delegate.execute();
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public long executeInsert() {
        return this.delegate.executeInsert();
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public Object getRawStatement() {
        return this.delegate;
    }

    @Override // org.greenrobot.greendao.database.DatabaseStatement
    public long simpleQueryForLong() {
        return this.delegate.simpleQueryForLong();
    }
}
