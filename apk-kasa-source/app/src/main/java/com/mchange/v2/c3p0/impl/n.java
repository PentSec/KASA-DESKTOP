package com.mchange.v2.c3p0.impl;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Hashtable;
import java.util.logging.Logger;
import javax.naming.Name;
import javax.naming.Referenceable;

/* JADX INFO: compiled from: JndiRefDataSourceBase.java */
/* JADX INFO: loaded from: classes3.dex */
public class n extends k implements Referenceable, Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final com.mchange.v2.naming.b f10004i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PropertyChangeSupport f10005a = new PropertyChangeSupport(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected VetoableChangeSupport f10006b = new VetoableChangeSupport(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10007c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f10008d = b6.a.v("factoryClassLocation", d.n());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile String f10009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Hashtable f10010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f10011g;

    static {
        com.mchange.v2.naming.b bVar = new com.mchange.v2.naming.b();
        f10004i = bVar;
        bVar.c("com.mchange.v2.c3p0.impl.C3P0JavaBeanObjectFactory");
        bVar.a("caching");
        bVar.a("factoryClassLocation");
        bVar.a("identityToken");
        bVar.a("jndiEnv");
        bVar.a("jndiName");
    }

    public n(boolean z11) {
        if (z11) {
            this.f10009e = e.a(this);
            com.mchange.v2.c3p0.b.j(this);
        }
    }

    private boolean eqOrBothNull(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public boolean a() {
        return this.f10007c;
    }

    public void addPropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.f10005a.addPropertyChangeListener(propertyChangeListener);
    }

    public void addVetoableChangeListener(VetoableChangeListener vetoableChangeListener) {
        this.f10006b.addVetoableChangeListener(vetoableChangeListener);
    }

    public void b(boolean z11) {
        boolean z12 = this.f10007c;
        this.f10007c = z11;
        if (z12 != z11) {
            this.f10005a.firePropertyChange("caching", z12, z11);
        }
    }

    protected String extraToStringInfo() {
        return null;
    }

    public String getFactoryClassLocation() {
        return this.f10008d;
    }

    @Override // com.mchange.v2.c3p0.impl.l
    public String getIdentityToken() {
        return this.f10009e;
    }

    public Hashtable getJndiEnv() {
        Hashtable hashtable = this.f10010f;
        if (hashtable != null) {
            return (Hashtable) hashtable.clone();
        }
        return null;
    }

    public Object getJndiName() {
        Object obj = this.f10011g;
        return obj instanceof Name ? ((Name) obj).clone() : obj;
    }

    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        return e.f9881d;
    }

    public void setFactoryClassLocation(String str) {
        String str2 = this.f10008d;
        this.f10008d = str;
        if (eqOrBothNull(str2, str)) {
            return;
        }
        this.f10005a.firePropertyChange("factoryClassLocation", str2, str);
    }

    public void setJndiEnv(Hashtable hashtable) {
        Hashtable hashtable2 = this.f10010f;
        this.f10010f = hashtable != null ? (Hashtable) hashtable.clone() : null;
        if (eqOrBothNull(hashtable2, hashtable)) {
            return;
        }
        this.f10005a.firePropertyChange("jndiEnv", hashtable2, hashtable);
    }

    public void setJndiName(Object obj) throws PropertyVetoException {
        Object obj2 = this.f10011g;
        if (!eqOrBothNull(obj2, obj)) {
            this.f10006b.fireVetoableChange("jndiName", obj2, obj);
        }
        this.f10011g = obj instanceof Name ? ((Name) obj).clone() : obj;
        if (eqOrBothNull(obj2, obj)) {
            return;
        }
        this.f10005a.firePropertyChange("jndiName", obj2, obj);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append(" [ ");
        stringBuffer.append("caching -> " + this.f10007c);
        stringBuffer.append(", ");
        stringBuffer.append("factoryClassLocation -> " + this.f10008d);
        stringBuffer.append(", ");
        stringBuffer.append("identityToken -> " + this.f10009e);
        stringBuffer.append(", ");
        stringBuffer.append("jndiEnv -> " + this.f10010f);
        stringBuffer.append(", ");
        stringBuffer.append("jndiName -> " + this.f10011g);
        String strExtraToStringInfo = extraToStringInfo();
        if (strExtraToStringInfo != null) {
            stringBuffer.append(strExtraToStringInfo);
        }
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
