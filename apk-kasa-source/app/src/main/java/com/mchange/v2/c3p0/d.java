package com.mchange.v2.c3p0;

import com.mchange.v2.c3p0.impl.j;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.sql.DataSource;

/* JADX INFO: compiled from: DriverManagerDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends j implements DataSource {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final i6.g f9819q = i6.d.e(d.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Driver f9820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f9821p;

    /* JADX INFO: compiled from: DriverManagerDataSource.java */
    class a implements PropertyChangeListener {
        a() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            if ("driverClass".equals(propertyChangeEvent.getPropertyName())) {
                synchronized (d.this) {
                    d.this.j(false);
                    if (((j) d.this).f9997c != null && ((j) d.this).f9997c.trim().length() == 0) {
                        ((j) d.this).f9997c = null;
                    }
                }
            }
        }
    }

    static {
        try {
            Class.forName("java.sql.DriverManager");
        } catch (Exception unused) {
            i6.g gVar = f9819q;
            i6.c cVar = i6.c.f77866k;
            if (gVar.f(cVar)) {
                gVar.h(cVar, "Could not load the DriverManager class?!?");
            }
            throw new InternalError("Could not load the DriverManager class?!?");
        }
    }

    public d() {
        this(true);
    }

    private synchronized void e() {
        this.f9820o = null;
    }

    private static boolean eqOrBothNull(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private synchronized Driver f() throws SQLException {
        if (this.f9820o != null) {
        } else {
            if (this.f9997c == null || !this.f9999e) {
                this.f9820o = DriverManager.getDriver(this.f10001g);
            } else {
                i6.g gVar = f9819q;
                if (gVar.f(i6.c.f77862g)) {
                    gVar.d("Circumventing DriverManager and instantiating driver class '" + this.f9997c + "' directly. (forceUseNamedDriverClass = " + this.f9999e + ")");
                }
                try {
                    this.f9820o = (Driver) Class.forName(this.f9997c).newInstance();
                    j(true);
                } catch (Exception e11) {
                    n6.a.c("Cannot instantiate specified JDBC driver. Exception while initializing named, forced-to-use driver class'" + this.f9997c + "'", e11);
                }
            }
        }
        return this.f9820o;
    }

    private synchronized void g() throws SQLException {
        try {
            if (!h()) {
                String str = this.f9997c;
                if (str != null) {
                    Class.forName(str);
                }
                j(true);
            }
        } catch (ClassNotFoundException e11) {
            i6.g gVar = f9819q;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Could not load driverClass " + this.f9997c, e11);
            }
        }
    }

    private synchronized boolean h() {
        return this.f9821p;
    }

    private final Properties i(String str, String str2) {
        Properties properties = (Properties) this.f10002i.clone();
        if (str != null) {
            properties.put("user", str);
        } else {
            properties.remove("user");
        }
        if (str2 != null) {
            properties.put("password", str2);
        } else {
            properties.remove("password");
        }
        return properties;
    }

    private boolean isWrapperForThis(Class<?> cls) {
        return cls.isAssignableFrom(d.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(boolean z11) {
        this.f9821p = z11;
        if (!z11) {
            e();
        }
    }

    private void k() {
        addPropertyChangeListener(new a());
    }

    @Override // javax.sql.DataSource
    public Connection getConnection() throws SQLException {
        g();
        Connection connectionConnect = f().connect(this.f10001g, this.f10002i);
        if (connectionConnect != null) {
            return connectionConnect;
        }
        throw new SQLException("Apparently, jdbc URL '" + this.f10001g + "' is not valid for the underlying driver [" + f() + "].");
    }

    @Override // javax.sql.CommonDataSource
    public PrintWriter getLogWriter() throws SQLException {
        return DriverManager.getLogWriter();
    }

    @Override // javax.sql.CommonDataSource
    public int getLoginTimeout() throws SQLException {
        return DriverManager.getLoginTimeout();
    }

    public synchronized String getPassword() {
        return this.f10002i.getProperty("password");
    }

    public synchronized String getUser() {
        return this.f10002i.getProperty("user");
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) throws SQLException {
        return isWrapperForThis(cls);
    }

    @Override // com.mchange.v2.c3p0.impl.j
    public synchronized void setJdbcUrl(String str) {
        super.setJdbcUrl(str);
        e();
    }

    @Override // javax.sql.CommonDataSource
    public void setLogWriter(PrintWriter printWriter) throws SQLException {
        DriverManager.setLogWriter(printWriter);
    }

    @Override // javax.sql.CommonDataSource
    public void setLoginTimeout(int i11) throws SQLException {
        DriverManager.setLoginTimeout(i11);
    }

    public synchronized void setPassword(String str) {
        String password = getPassword();
        if (!eqOrBothNull(str, password)) {
            if (str != null) {
                this.f10002i.put("password", str);
            } else {
                this.f10002i.remove("password");
            }
            this.f9995a.firePropertyChange("password", password, str);
        }
    }

    public synchronized void setUser(String str) {
        String user = getUser();
        if (!eqOrBothNull(str, user)) {
            if (str != null) {
                this.f10002i.put("user", str);
            } else {
                this.f10002i.remove("user");
            }
            this.f9995a.firePropertyChange("user", user, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) throws SQLException {
        if (isWrapperForThis(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    public d(boolean z11) {
        super(z11);
        this.f9821p = false;
        k();
        String strV = b6.a.v("user", null);
        String strV2 = b6.a.v("password", null);
        if (strV != null) {
            setUser(strV);
        }
        if (strV2 != null) {
            setPassword(strV2);
        }
    }

    @Override // javax.sql.DataSource
    public Connection getConnection(String str, String str2) throws SQLException {
        g();
        Connection connectionConnect = f().connect(this.f10001g, i(str, str2));
        if (connectionConnect != null) {
            return connectionConnect;
        }
        throw new SQLException("Apparently, jdbc URL '" + this.f10001g + "' is not valid for the underlying driver [" + f() + "].");
    }
}
