package com.mchange.v2.c3p0.impl;

import com.mchange.v2.ser.UnsupportedVersionException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class DbAuth implements Serializable {
    private static final short VERSION = 1;
    static final long serialVersionUID = 1;
    transient String password;
    transient String username;

    public DbAuth(String str, String str2) {
        this.username = str;
        this.password = str2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        short s11 = objectInputStream.readShort();
        if (s11 != 1) {
            throw new UnsupportedVersionException(this, s11);
        }
        this.username = (String) objectInputStream.readObject();
        this.password = (String) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
        objectOutputStream.writeObject(this.username);
        objectOutputStream.writeObject(this.password);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DbAuth.class != obj.getClass()) {
            return false;
        }
        DbAuth dbAuth = (DbAuth) obj;
        return h6.b.a(this.username, dbAuth.username) && h6.b.a(this.password, dbAuth.password);
    }

    public String getMaskedUserString() {
        return getMaskedUserString(2, 8);
    }

    public String getPassword() {
        return this.password;
    }

    public String getUser() {
        return this.username;
    }

    public int hashCode() {
        return h6.b.b(this.username) ^ h6.b.b(this.password);
    }

    private String getMaskedUserString(int i11, int i12) {
        if (this.username == null) {
            return "null";
        }
        StringBuffer stringBuffer = new StringBuffer(32);
        if (this.username.length() >= i11) {
            stringBuffer.append(this.username.substring(0, i11));
            int i13 = i12 - i11;
            for (int i14 = 0; i14 < i13; i14++) {
                stringBuffer.append('*');
            }
        } else {
            stringBuffer.append(this.username);
        }
        return stringBuffer.toString();
    }
}
