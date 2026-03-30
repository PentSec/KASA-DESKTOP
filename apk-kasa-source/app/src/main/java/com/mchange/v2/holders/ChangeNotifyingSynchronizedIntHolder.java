package com.mchange.v2.holders;

import com.mchange.v2.ser.UnsupportedVersionException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class ChangeNotifyingSynchronizedIntHolder implements Serializable {
    private static final short VERSION = 1;
    static final long serialVersionUID = 1;
    transient boolean notify_all;
    transient int value;

    public ChangeNotifyingSynchronizedIntHolder(int i11, boolean z11) {
        this.value = i11;
        this.notify_all = z11;
    }

    private void doNotify() {
        if (this.notify_all) {
            notifyAll();
        } else {
            notify();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        short s11 = objectInputStream.readShort();
        if (s11 != 1) {
            throw new UnsupportedVersionException(this, s11);
        }
        this.value = objectInputStream.readInt();
        this.notify_all = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
        objectOutputStream.writeInt(this.value);
        objectOutputStream.writeBoolean(this.notify_all);
    }

    public synchronized void decrement() {
        this.value--;
        doNotify();
    }

    public synchronized int getValue() {
        return this.value;
    }

    public synchronized void increment() {
        this.value++;
        doNotify();
    }

    public synchronized void setValue(int i11) {
        if (i11 != this.value) {
            this.value = i11;
            doNotify();
        }
    }

    public ChangeNotifyingSynchronizedIntHolder() {
        this(0, true);
    }
}
