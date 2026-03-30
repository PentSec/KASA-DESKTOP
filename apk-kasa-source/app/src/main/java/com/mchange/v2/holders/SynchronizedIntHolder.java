package com.mchange.v2.holders;

import com.mchange.v2.ser.UnsupportedVersionException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class SynchronizedIntHolder implements Serializable {
    private static final short VERSION = 1;
    static final long serialVersionUID = 1;
    transient int value;

    public SynchronizedIntHolder(int i11) {
        this.value = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        short s11 = objectInputStream.readShort();
        if (s11 != 1) {
            throw new UnsupportedVersionException(this, s11);
        }
        this.value = objectInputStream.readInt();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
        objectOutputStream.writeInt(this.value);
    }

    public synchronized void decrement() {
        this.value--;
    }

    public synchronized int getValue() {
        return this.value;
    }

    public synchronized void increment() {
        this.value++;
    }

    public synchronized void setValue(int i11) {
        this.value = i11;
    }

    public SynchronizedIntHolder() {
        this(0);
    }
}
