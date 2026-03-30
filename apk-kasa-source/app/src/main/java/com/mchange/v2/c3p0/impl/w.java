package com.mchange.v2.c3p0.impl;

import com.mchange.v2.naming.ReferenceIndirector;
import com.mchange.v2.ser.IndirectlySerialized;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Collections;
import java.util.Map;
import java.util.logging.Logger;
import javax.naming.NamingException;
import javax.naming.Reference;
import javax.naming.Referenceable;
import javax.sql.ConnectionPoolDataSource;

/* JADX INFO: compiled from: PoolBackedDataSourceBase.java */
/* JADX INFO: loaded from: classes3.dex */
public class w extends k implements Referenceable, Serializable {
    private static final short VERSION = 1;
    static final com.mchange.v2.naming.b referenceMaker;
    private static final long serialVersionUID = 1;
    private ConnectionPoolDataSource connectionPoolDataSource;
    private volatile String identityToken;
    protected PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    protected VetoableChangeSupport vcs = new VetoableChangeSupport(this);
    private String dataSourceName = b6.a.v("dataSourceName", d.k());
    private Map extensions = b6.a.t();
    private String factoryClassLocation = b6.a.v("factoryClassLocation", d.n());
    private int numHelperThreads = b6.a.u("numHelperThreads", d.E());

    static {
        com.mchange.v2.naming.b bVar = new com.mchange.v2.naming.b();
        referenceMaker = bVar;
        bVar.c("com.mchange.v2.c3p0.impl.C3P0JavaBeanObjectFactory");
        bVar.a("connectionPoolDataSource");
        bVar.a("dataSourceName");
        bVar.a("extensions");
        bVar.a("factoryClassLocation");
        bVar.a("identityToken");
        bVar.a("numHelperThreads");
    }

    private w() {
    }

    private boolean eqOrBothNull(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        short s11 = objectInputStream.readShort();
        if (s11 != 1) {
            throw new IOException("Unsupported Serialized Version: " + ((int) s11));
        }
        Object object = objectInputStream.readObject();
        if (object instanceof IndirectlySerialized) {
            object = ((IndirectlySerialized) object).getObject();
        }
        this.connectionPoolDataSource = (ConnectionPoolDataSource) object;
        this.dataSourceName = (String) objectInputStream.readObject();
        Object object2 = objectInputStream.readObject();
        if (object2 instanceof IndirectlySerialized) {
            object2 = ((IndirectlySerialized) object2).getObject();
        }
        this.extensions = (Map) object2;
        this.factoryClassLocation = (String) objectInputStream.readObject();
        this.identityToken = (String) objectInputStream.readObject();
        this.numHelperThreads = objectInputStream.readInt();
        this.pcs = new PropertyChangeSupport(this);
        this.vcs = new VetoableChangeSupport(this);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
        try {
            m6.c.d(this.connectionPoolDataSource);
            objectOutputStream.writeObject(this.connectionPoolDataSource);
        } catch (NotSerializableException e11) {
            i6.d.e(getClass()).i(i6.c.f77861f, "Direct serialization provoked a NotSerializableException! Trying indirect.", e11);
            try {
                objectOutputStream.writeObject(new ReferenceIndirector().a(this.connectionPoolDataSource));
            } catch (IOException e12) {
                throw e12;
            } catch (Exception e13) {
                throw new IOException("Problem indirectly serializing connectionPoolDataSource: " + e13.toString());
            }
        }
        objectOutputStream.writeObject(this.dataSourceName);
        try {
            m6.c.d(this.extensions);
            objectOutputStream.writeObject(this.extensions);
        } catch (NotSerializableException e14) {
            i6.d.e(getClass()).i(i6.c.f77861f, "Direct serialization provoked a NotSerializableException! Trying indirect.", e14);
            try {
                objectOutputStream.writeObject(new ReferenceIndirector().a(this.extensions));
            } catch (IOException e15) {
                throw e15;
            } catch (Exception e16) {
                throw new IOException("Problem indirectly serializing extensions: " + e16.toString());
            }
        }
        objectOutputStream.writeObject(this.factoryClassLocation);
        objectOutputStream.writeObject(this.identityToken);
        objectOutputStream.writeInt(this.numHelperThreads);
    }

    public void addPropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.pcs.addPropertyChangeListener(propertyChangeListener);
    }

    public void addVetoableChangeListener(VetoableChangeListener vetoableChangeListener) {
        this.vcs.addVetoableChangeListener(vetoableChangeListener);
    }

    protected String extraToStringInfo() {
        return null;
    }

    public synchronized ConnectionPoolDataSource getConnectionPoolDataSource() {
        return this.connectionPoolDataSource;
    }

    public synchronized String getDataSourceName() {
        return this.dataSourceName;
    }

    public synchronized Map getExtensions() {
        return Collections.unmodifiableMap(this.extensions);
    }

    public synchronized String getFactoryClassLocation() {
        return this.factoryClassLocation;
    }

    @Override // com.mchange.v2.c3p0.impl.l
    public String getIdentityToken() {
        return this.identityToken;
    }

    public synchronized int getNumHelperThreads() {
        return this.numHelperThreads;
    }

    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        return e.f9881d;
    }

    public PropertyChangeListener[] getPropertyChangeListeners() {
        return this.pcs.getPropertyChangeListeners();
    }

    protected PropertyChangeSupport getPropertyChangeSupport() {
        return this.pcs;
    }

    public Reference getReference() throws NamingException {
        return referenceMaker.b(this);
    }

    public VetoableChangeListener[] getVetoableChangeListeners() {
        return this.vcs.getVetoableChangeListeners();
    }

    protected VetoableChangeSupport getVetoableChangeSupport() {
        return this.vcs;
    }

    public void removePropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.pcs.removePropertyChangeListener(propertyChangeListener);
    }

    public void removeVetoableChangeListener(VetoableChangeListener vetoableChangeListener) {
        this.vcs.removeVetoableChangeListener(vetoableChangeListener);
    }

    public synchronized void setConnectionPoolDataSource(ConnectionPoolDataSource connectionPoolDataSource) throws PropertyVetoException {
        ConnectionPoolDataSource connectionPoolDataSource2 = this.connectionPoolDataSource;
        if (!eqOrBothNull(connectionPoolDataSource2, connectionPoolDataSource)) {
            this.vcs.fireVetoableChange("connectionPoolDataSource", connectionPoolDataSource2, connectionPoolDataSource);
        }
        this.connectionPoolDataSource = connectionPoolDataSource;
        if (!eqOrBothNull(connectionPoolDataSource2, connectionPoolDataSource)) {
            this.pcs.firePropertyChange("connectionPoolDataSource", connectionPoolDataSource2, connectionPoolDataSource);
        }
    }

    public synchronized void setDataSourceName(String str) {
        String str2 = this.dataSourceName;
        this.dataSourceName = str;
        if (!eqOrBothNull(str2, str)) {
            this.pcs.firePropertyChange("dataSourceName", str2, str);
        }
    }

    public synchronized void setExtensions(Map map) {
        this.extensions = Collections.unmodifiableMap(map);
    }

    public synchronized void setFactoryClassLocation(String str) {
        this.factoryClassLocation = str;
    }

    public void setIdentityToken(String str) {
        String str2 = this.identityToken;
        this.identityToken = str;
        if (eqOrBothNull(str2, str)) {
            return;
        }
        this.pcs.firePropertyChange("identityToken", str2, str);
    }

    public synchronized void setNumHelperThreads(int i11) {
        int i12 = this.numHelperThreads;
        this.numHelperThreads = i11;
        if (i12 != i11) {
            this.pcs.firePropertyChange("numHelperThreads", i12, i11);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append(" [ ");
        stringBuffer.append("connectionPoolDataSource -> " + this.connectionPoolDataSource);
        stringBuffer.append(", ");
        stringBuffer.append("dataSourceName -> " + this.dataSourceName);
        stringBuffer.append(", ");
        stringBuffer.append("extensions -> " + this.extensions);
        stringBuffer.append(", ");
        stringBuffer.append("factoryClassLocation -> " + this.factoryClassLocation);
        stringBuffer.append(", ");
        stringBuffer.append("identityToken -> " + this.identityToken);
        stringBuffer.append(", ");
        stringBuffer.append("numHelperThreads -> " + this.numHelperThreads);
        String strExtraToStringInfo = extraToStringInfo();
        if (strExtraToStringInfo != null) {
            stringBuffer.append(strExtraToStringInfo);
        }
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    public void addPropertyChangeListener(String str, PropertyChangeListener propertyChangeListener) {
        this.pcs.addPropertyChangeListener(str, propertyChangeListener);
    }

    public void removePropertyChangeListener(String str, PropertyChangeListener propertyChangeListener) {
        this.pcs.removePropertyChangeListener(str, propertyChangeListener);
    }

    public w(boolean z11) {
        if (z11) {
            this.identityToken = e.a(this);
            com.mchange.v2.c3p0.b.j(this);
        }
    }
}
