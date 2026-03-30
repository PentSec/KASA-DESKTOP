package com.mchange.v2.holders;

import com.mchange.v2.ser.UnsupportedVersionException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class SynchronizedLongHolder implements Serializable {
    private static final short VERSION = 1;
    static final long serialVersionUID = 1;
    transient long value;

    public SynchronizedLongHolder(long j11) {
        this.value = j11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        short s11 = objectInputStream.readShort();
        if (s11 != 1) {
            throw new UnsupportedVersionException(this, s11);
        }
        this.value = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
        objectOutputStream.writeLong(this.value);
    }

    public synchronized long getValue() {
        return this.value;
    }

    public synchronized void setValue(long j11) {
        this.value = j11;
    }

    public SynchronizedLongHolder() {
        this(0L);
    }
}
