package com.mchange.v2.c3p0.impl;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Properties;
import java.util.logging.Logger;
import javax.naming.Referenceable;

/* JADX INFO: compiled from: DriverManagerDataSourceBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends k implements Referenceable, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final com.mchange.v2.naming.b f9994k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f9996b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f10000f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PropertyChangeSupport f9995a = new PropertyChangeSupport(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f9997c = b6.a.v("driverClass", d.m());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f9998d = b6.a.v("factoryClassLocation", d.n());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f9999e = b6.a.s("forceUseNamedDriverClass", d.q());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f10001g = b6.a.v("jdbcUrl", d.v());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Properties f10002i = new AuthMaskingProperties();

    static {
        com.mchange.v2.naming.b bVar = new com.mchange.v2.naming.b();
        f9994k = bVar;
        bVar.c("com.mchange.v2.c3p0.impl.C3P0JavaBeanObjectFactory");
        bVar.a("description");
        bVar.a("driverClass");
        bVar.a("factoryClassLocation");
        bVar.a("forceUseNamedDriverClass");
        bVar.a("identityToken");
        bVar.a("jdbcUrl");
        bVar.a("properties");
    }

    public j(boolean z11) {
        if (z11) {
            this.f10000f = e.a(this);
            com.mchange.v2.c3p0.b.j(this);
        }
    }

    private boolean eqOrBothNull(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void addPropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.f9995a.addPropertyChangeListener(propertyChangeListener);
    }

    protected String extraToStringInfo() {
        return null;
    }

    public synchronized String getDescription() {
        return this.f9996b;
    }

    public synchronized String getDriverClass() {
        return this.f9997c;
    }

    public synchronized String getFactoryClassLocation() {
        return this.f9998d;
    }

    @Override // com.mchange.v2.c3p0.impl.l
    public String getIdentityToken() {
        return this.f10000f;
    }

    public synchronized String getJdbcUrl() {
        return this.f10001g;
    }

    public Logger getParentLogger() throws SQLFeatureNotSupportedException {
        return e.f9881d;
    }

    public synchronized Properties getProperties() {
        return AuthMaskingProperties.fromAnyProperties(this.f10002i);
    }

    public synchronized boolean isForceUseNamedDriverClass() {
        return this.f9999e;
    }

    public synchronized void setDescription(String str) {
        this.f9996b = str;
    }

    public synchronized void setDriverClass(String str) {
        String str2 = this.f9997c;
        this.f9997c = str;
        if (!eqOrBothNull(str2, str)) {
            this.f9995a.firePropertyChange("driverClass", str2, str);
        }
    }

    public synchronized void setFactoryClassLocation(String str) {
        this.f9998d = str;
    }

    public synchronized void setForceUseNamedDriverClass(boolean z11) {
        this.f9999e = z11;
    }

    public synchronized void setJdbcUrl(String str) {
        this.f10001g = str;
    }

    public synchronized void setProperties(Properties properties) {
        Properties properties2 = this.f10002i;
        this.f10002i = AuthMaskingProperties.fromAnyProperties(properties);
        if (!eqOrBothNull(properties2, properties)) {
            this.f9995a.firePropertyChange("properties", properties2, properties);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append(" [ ");
        stringBuffer.append("description -> " + this.f9996b);
        stringBuffer.append(", ");
        stringBuffer.append("driverClass -> " + this.f9997c);
        stringBuffer.append(", ");
        stringBuffer.append("factoryClassLocation -> " + this.f9998d);
        stringBuffer.append(", ");
        stringBuffer.append("forceUseNamedDriverClass -> " + this.f9999e);
        stringBuffer.append(", ");
        stringBuffer.append("identityToken -> " + this.f10000f);
        stringBuffer.append(", ");
        stringBuffer.append("jdbcUrl -> " + this.f10001g);
        stringBuffer.append(", ");
        stringBuffer.append("properties -> " + this.f10002i);
        String strExtraToStringInfo = extraToStringInfo();
        if (strExtraToStringInfo != null) {
            stringBuffer.append(strExtraToStringInfo);
        }
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
