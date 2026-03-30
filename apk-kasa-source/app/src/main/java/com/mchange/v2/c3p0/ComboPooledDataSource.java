package com.mchange.v2.c3p0;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class ComboPooledDataSource extends AbstractComboPooledDataSource {
    private static final short VERSION = 2;
    private static final long serialVersionUID = 1;

    public ComboPooledDataSource() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        short s11 = objectInputStream.readShort();
        if (s11 == 2) {
            return;
        }
        throw new IOException("Unsupported Serialized Version: " + ((int) s11));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(2);
    }

    public ComboPooledDataSource(boolean z11) {
        super(z11);
    }

    public ComboPooledDataSource(String str) {
        super(str);
    }
}
