package com.mchange.v2.c3p0.debug;

import com.mchange.v2.c3p0.AbstractComboPooledDataSource;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.SQLException;

/* JADX INFO: loaded from: classes3.dex */
public final class AfterCloseLoggingComboPooledDataSource extends AbstractComboPooledDataSource {
    private static final short VERSION = 1;
    private static final long serialVersionUID = 1;

    public AfterCloseLoggingComboPooledDataSource() {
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

    @Override // com.mchange.v2.c3p0.impl.c, javax.sql.DataSource
    public Connection getConnection() throws SQLException {
        return a.b(super.getConnection());
    }

    public AfterCloseLoggingComboPooledDataSource(boolean z11) {
        super(z11);
    }

    @Override // com.mchange.v2.c3p0.impl.c, javax.sql.DataSource
    public Connection getConnection(String str, String str2) throws SQLException {
        return a.b(super.getConnection(str, str2));
    }

    public AfterCloseLoggingComboPooledDataSource(String str) {
        super(str);
    }
}
