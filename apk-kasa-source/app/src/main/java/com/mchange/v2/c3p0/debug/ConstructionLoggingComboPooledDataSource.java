package com.mchange.v2.c3p0.debug;

import com.mchange.v2.c3p0.AbstractComboPooledDataSource;
import i6.c;
import i6.d;
import i6.g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class ConstructionLoggingComboPooledDataSource extends AbstractComboPooledDataSource {
    private static final short VERSION = 1;
    static final g logger = d.e(ConstructionLoggingComboPooledDataSource.class);
    private static final long serialVersionUID = 1;

    public ConstructionLoggingComboPooledDataSource() {
        g gVar = logger;
        c cVar = c.f77861f;
        if (gVar.f(cVar)) {
            gVar.i(cVar, "Creation of ConstructionLoggingComboPooledDataSource.", new Exception("DEBUG STACK TRACE -- CREATION OF ConstructionLoggingComboPooledDataSource"));
        }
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

    public ConstructionLoggingComboPooledDataSource(boolean z11) {
        super(z11);
        g gVar = logger;
        c cVar = c.f77861f;
        if (gVar.f(cVar)) {
            gVar.i(cVar, "Creation of ConstructionLoggingComboPooledDataSource.", new Exception("DEBUG STACK TRACE -- CREATION OF ConstructionLoggingComboPooledDataSource"));
        }
    }

    public ConstructionLoggingComboPooledDataSource(String str) {
        super(str);
        g gVar = logger;
        c cVar = c.f77861f;
        if (gVar.f(cVar)) {
            gVar.i(cVar, "Creation of ConstructionLoggingComboPooledDataSource.", new Exception("DEBUG STACK TRACE -- CREATION OF ConstructionLoggingComboPooledDataSource"));
        }
    }
}
