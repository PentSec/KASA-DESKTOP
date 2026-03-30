package com.mchange.rmi;

import com.mchange.io.UnsupportedVersionException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.Remote;
import java.rmi.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public class RMIRegistryCallingCard implements Serializable {
    private static final short VERSION = 1;
    static final long serialVersionUID = 1;
    transient Remote cached;
    transient String url;

    public RMIRegistryCallingCard(String str, int i11, String str2) {
        this.cached = null;
        this.url = "//" + str.toLowerCase() + ':' + i11 + '/' + str2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        short s11 = objectInputStream.readShort();
        if (s11 == 1) {
            this.url = objectInputStream.readUTF();
            return;
        }
        throw new UnsupportedVersionException(getClass().getName() + "; Bad version: " + ((int) s11));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
        objectOutputStream.writeUTF(this.url);
    }

    public boolean equals(Object obj) {
        return (obj instanceof RMIRegistryCallingCard) && this.url.equals(((RMIRegistryCallingCard) obj).url);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.rmi.RemoteException */
    public Remote findRemote() throws ServiceUnavailableException, RemoteException {
        Remote remote = this.cached;
        if (remote instanceof a) {
            try {
                ((a) remote).a();
                return this.cached;
            } catch (RemoteException unused) {
                this.cached = null;
                return findRemote();
            }
        }
        try {
            Remote remoteLookup = Naming.lookup(this.url);
            if (remoteLookup instanceof a) {
                this.cached = remoteLookup;
            }
            return remoteLookup;
        } catch (NotBoundException unused2) {
            throw new ServiceUnavailableException("Object Not Bound: " + this.url);
        } catch (MalformedURLException unused3) {
            throw new ServiceUnavailableException("Uh oh. Bad url. It never will be available: " + this.url);
        }
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return super.toString() + " [" + this.url + "];";
    }

    public RMIRegistryCallingCard(String str, String str2) {
        this(str, 1099, str2);
    }
}
