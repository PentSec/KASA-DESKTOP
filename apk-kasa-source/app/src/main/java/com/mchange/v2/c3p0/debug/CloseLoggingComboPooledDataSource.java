package com.mchange.v2.c3p0.debug;

import com.mchange.v2.c3p0.AbstractComboPooledDataSource;
import i6.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes3.dex */
public final class CloseLoggingComboPooledDataSource extends AbstractComboPooledDataSource {
    private static final short VERSION = 1;
    private static final long serialVersionUID = 1;
    volatile c level;

    public CloseLoggingComboPooledDataSource() {
        this.level = c.f77864i;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        short s11 = objectInputStream.readShort();
        if (s11 == 1) {
            return;
        }
        throw new IOException("Unsupported Serialized Version: " + ((int) s11));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
    }

    public c getCloseLogLevel() {
        return this.level;
    }

    @Override // com.mchange.v2.c3p0.impl.c, javax.sql.DataSource
    public Connection getConnection() throws SQLException {
        return new b(super.getConnection(), this.level);
    }

    public void setCloseLogLevel(c cVar) {
        this.level = cVar;
    }

    @Override // com.mchange.v2.c3p0.impl.c, javax.sql.DataSource
    public Connection getConnection(String str, String str2) throws SQLException {
        return new b(super.getConnection(str, str2), this.level);
    }

    public CloseLoggingComboPooledDataSource(boolean z11) {
        super(z11);
        this.level = c.f77864i;
    }

    public CloseLoggingComboPooledDataSource(String str) {
        super(str);
        this.level = c.f77864i;
    }
}
