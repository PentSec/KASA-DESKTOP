package com.mchange.v2.c3p0.impl;

import java.beans.IntrospectionException;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import javax.sql.ConnectionPoolDataSource;

/* JADX INFO: compiled from: AbstractPoolBackedDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends w implements com.mchange.v2.c3p0.f {
    static final String NO_CPDS_ERR_MSG = "Attempted to use an uninitialized PoolBackedDataSource. Please call setConnectionPoolDataSource( ... ) to initialize.";
    private static final short VERSION = 1;
    static final i6.g logger = i6.d.e(c.class);
    private static final long serialVersionUID = 1;
    transient boolean is_closed;
    transient i poolManager;

    /* JADX INFO: compiled from: AbstractPoolBackedDataSource.java */
    class a implements PropertyChangeListener {
        a() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            c.this.resetPoolManager(false);
        }
    }

    protected c(boolean z11) {
        super(z11);
        this.is_closed = false;
        setUpPropertyEvents();
    }

    private h assertAuthPool(String str, String str2) throws SQLException {
        h hVarR = getPoolManager().R(str, str2, false);
        if (hVarR != null) {
            return hVarR;
        }
        throw new SQLException("No pool has been yet been established for Connections authenticated by user '" + str + "' with the password provided. [Use getConnection( username, password ) to initialize such a pool.]");
    }

    private synchronized ConnectionPoolDataSource assertCpds() throws SQLException {
        ConnectionPoolDataSource connectionPoolDataSource;
        if (this.is_closed) {
            throw new SQLException(this + " has been closed() -- you can no longer use it.");
        }
        connectionPoolDataSource = getConnectionPoolDataSource();
        if (connectionPoolDataSource == null) {
            throw new SQLException(NO_CPDS_ERR_MSG);
        }
        return connectionPoolDataSource;
    }

    private synchronized i getPoolManager() throws SQLException {
        if (this.poolManager == null) {
            this.poolManager = new i(assertCpds(), null, null, getNumHelperThreads(), getIdentityToken(), getDataSourceName());
            i6.g gVar = logger;
            if (gVar.f(i6.c.f77864i)) {
                gVar.info("Initializing c3p0 pool... " + toString(true));
            }
        }
        return this.poolManager;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        short s11 = objectInputStream.readShort();
        if (s11 == 1) {
            setUpPropertyEvents();
            return;
        }
        throw new IOException("Unsupported Serialized Version: " + ((int) s11));
    }

    private void setUpPropertyEvents() {
        addPropertyChangeListener(new a());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeShort(1);
    }

    public void close() {
        synchronized (this) {
            resetPoolManager();
            this.is_closed = true;
        }
        com.mchange.v2.c3p0.b.h(this);
        i6.g gVar = logger;
        i6.c cVar = i6.c.f77863h;
        if (gVar.f(cVar)) {
            gVar.i(cVar, getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " has been closed. ", new Exception("DEBUG STACK TRACE for PoolBackedDataSource.close()."));
        }
    }

    public Collection getAllUsers() throws SQLException {
        LinkedList linkedList = new LinkedList();
        Iterator it = getPoolManager().z().iterator();
        while (it.hasNext()) {
            linkedList.add(((DbAuth) it.next()).getUser());
        }
        return Collections.unmodifiableList(linkedList);
    }

    public Connection getConnection() throws SQLException {
        return getPoolManager().O().h().getConnection();
    }

    @Override // com.mchange.v2.c3p0.impl.w, com.mchange.v2.c3p0.f
    public String getDataSourceName() {
        String dataSourceName = super.getDataSourceName();
        return dataSourceName == null ? getIdentityToken() : dataSourceName;
    }

    public float getEffectivePropertyCycle(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).k();
    }

    public float getEffectivePropertyCycleDefaultUser() throws SQLException {
        return getPoolManager().O().k();
    }

    public Throwable getLastAcquisitionFailure(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).l();
    }

    public Throwable getLastAcquisitionFailureDefaultUser() throws SQLException {
        return getPoolManager().O().l();
    }

    public Throwable getLastCheckinFailure(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).m();
    }

    public Throwable getLastCheckinFailureDefaultUser() throws SQLException {
        return getPoolManager().O().m();
    }

    public Throwable getLastCheckoutFailure(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).n();
    }

    public Throwable getLastCheckoutFailureDefaultUser() throws SQLException {
        return getPoolManager().O().n();
    }

    public Throwable getLastConnectionTestFailure(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).o();
    }

    public Throwable getLastConnectionTestFailureDefaultUser() throws SQLException {
        return getPoolManager().O().o();
    }

    public Throwable getLastIdleTestFailure(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).p();
    }

    public Throwable getLastIdleTestFailureDefaultUser() throws SQLException {
        return getPoolManager().O().p();
    }

    @Override // javax.sql.CommonDataSource
    public PrintWriter getLogWriter() throws SQLException {
        return assertCpds().getLogWriter();
    }

    @Override // javax.sql.CommonDataSource
    public int getLoginTimeout() throws SQLException {
        return assertCpds().getLoginTimeout();
    }

    public int getNumBusyConnections() throws SQLException {
        return getPoolManager().O().q();
    }

    public int getNumBusyConnectionsAllUsers() throws SQLException {
        return getPoolManager().I();
    }

    public int getNumBusyConnectionsDefaultUser() throws SQLException {
        return getNumBusyConnections();
    }

    public int getNumConnections() throws SQLException {
        return getPoolManager().O().r();
    }

    public int getNumConnectionsAllUsers() throws SQLException {
        return getPoolManager().J();
    }

    public int getNumConnectionsDefaultUser() throws SQLException {
        return getNumConnections();
    }

    public long getNumFailedCheckins(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).s();
    }

    public long getNumFailedCheckinsDefaultUser() throws SQLException {
        return getPoolManager().O().s();
    }

    public long getNumFailedCheckouts(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).t();
    }

    public long getNumFailedCheckoutsDefaultUser() throws SQLException {
        return getPoolManager().O().t();
    }

    public long getNumFailedIdleTests(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).u();
    }

    public long getNumFailedIdleTestsDefaultUser() throws SQLException {
        return getPoolManager().O().u();
    }

    public int getNumIdleConnections() throws SQLException {
        return getPoolManager().O().v();
    }

    public int getNumIdleConnectionsAllUsers() throws SQLException {
        return getPoolManager().K();
    }

    public int getNumIdleConnectionsDefaultUser() throws SQLException {
        return getNumIdleConnections();
    }

    public int getNumThreadsAwaitingCheckout(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).w();
    }

    public int getNumThreadsAwaitingCheckoutDefaultUser() throws SQLException {
        return getPoolManager().O().w();
    }

    public int getNumUnclosedOrphanedConnections() throws SQLException {
        return getPoolManager().O().x();
    }

    public int getNumUnclosedOrphanedConnectionsAllUsers() throws SQLException {
        return getPoolManager().M();
    }

    public int getNumUnclosedOrphanedConnectionsDefaultUser() throws SQLException {
        return getNumUnclosedOrphanedConnections();
    }

    public int getNumUserPools() throws SQLException {
        return getPoolManager().L();
    }

    public long getStartTimeMillis(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).y();
    }

    public long getStartTimeMillisDefaultUser() throws SQLException {
        return getPoolManager().O().y();
    }

    public int getStatementCacheNumCheckedOut(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).z();
    }

    public int getStatementCacheNumCheckedOutDefaultUser() throws SQLException {
        return getPoolManager().O().z();
    }

    public int getStatementCacheNumCheckedOutStatementsAllUsers() throws SQLException {
        return getPoolManager().V();
    }

    public int getStatementCacheNumConnectionsWithCachedStatements(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).A();
    }

    public int getStatementCacheNumConnectionsWithCachedStatementsAllUsers() throws SQLException {
        return getPoolManager().W();
    }

    public int getStatementCacheNumConnectionsWithCachedStatementsDefaultUser() throws SQLException {
        return getPoolManager().O().A();
    }

    public int getStatementCacheNumStatements(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).B();
    }

    public int getStatementCacheNumStatementsAllUsers() throws SQLException {
        return getPoolManager().Y();
    }

    public int getStatementCacheNumStatementsDefaultUser() throws SQLException {
        return getPoolManager().O().B();
    }

    public int getStatementDestroyerNumActiveThreads() throws SQLException {
        return getPoolManager().Z();
    }

    public int getStatementDestroyerNumConnectionsInUse(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).C();
    }

    public int getStatementDestroyerNumConnectionsInUseAllUsers() throws SQLException {
        return getPoolManager().a0();
    }

    public int getStatementDestroyerNumConnectionsInUseDefaultUser() throws SQLException {
        return getPoolManager().O().C();
    }

    public int getStatementDestroyerNumConnectionsWithDeferredDestroyStatements(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).D();
    }

    public int getStatementDestroyerNumConnectionsWithDeferredDestroyStatementsAllUsers() throws SQLException {
        return getPoolManager().b0();
    }

    public int getStatementDestroyerNumConnectionsWithDeferredDestroyStatementsDefaultUser() throws SQLException {
        return getPoolManager().O().D();
    }

    public int getStatementDestroyerNumDeferredDestroyStatements(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).E();
    }

    public int getStatementDestroyerNumDeferredDestroyStatementsAllUsers() throws SQLException {
        return getPoolManager().c0();
    }

    public int getStatementDestroyerNumDeferredDestroyStatementsDefaultUser() throws SQLException {
        return getPoolManager().O().E();
    }

    public int getStatementDestroyerNumIdleThreads() throws SQLException {
        return getPoolManager().d0();
    }

    public int getStatementDestroyerNumTasksPending() throws SQLException {
        return getPoolManager().e0();
    }

    public int getStatementDestroyerNumThreads() throws SQLException {
        return getPoolManager().f0();
    }

    public int getThreadPoolNumActiveThreads() throws SQLException {
        return getPoolManager().l0();
    }

    public int getThreadPoolNumIdleThreads() throws SQLException {
        return getPoolManager().m0();
    }

    public int getThreadPoolNumTasksPending() throws SQLException {
        return getPoolManager().n0();
    }

    public int getThreadPoolSize() throws SQLException {
        return getPoolManager().o0();
    }

    public long getUpTimeMillis(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).F();
    }

    public long getUpTimeMillisDefaultUser() throws SQLException {
        return getPoolManager().O().F();
    }

    public synchronized void hardReset() {
        resetPoolManager();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    protected void initializeNamedConfig(String str, boolean z11) throws IntrospectionException {
        if (str != null) {
            try {
                b6.a.c(this, str, z11);
                if (getDataSourceName().equals(getIdentityToken())) {
                    setDataSourceName(str);
                }
            } catch (Exception e11) {
                i6.g gVar = logger;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "Error binding PoolBackedDataSource to named-config '" + str + "'. Some default-config values may be used.", e11);
                }
            }
        }
    }

    public boolean isWrapperFor(Class<?> cls) throws SQLException {
        return isWrapperForThis(cls);
    }

    protected final boolean isWrapperForThis(Class<?> cls) {
        return cls.isAssignableFrom(getClass());
    }

    public synchronized void resetPoolManager() {
        resetPoolManager(true);
    }

    public String sampleLastAcquisitionFailureStackTrace(String str, String str2) throws SQLException {
        Throwable lastAcquisitionFailure = getLastAcquisitionFailure(str, str2);
        if (lastAcquisitionFailure == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastAcquisitionFailure);
    }

    public String sampleLastAcquisitionFailureStackTraceDefaultUser() throws SQLException {
        Throwable lastAcquisitionFailureDefaultUser = getLastAcquisitionFailureDefaultUser();
        if (lastAcquisitionFailureDefaultUser == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastAcquisitionFailureDefaultUser);
    }

    public String sampleLastCheckinFailureStackTrace(String str, String str2) throws SQLException {
        Throwable lastCheckinFailure = getLastCheckinFailure(str, str2);
        if (lastCheckinFailure == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastCheckinFailure);
    }

    public String sampleLastCheckinFailureStackTraceDefaultUser() throws SQLException {
        Throwable lastCheckinFailureDefaultUser = getLastCheckinFailureDefaultUser();
        if (lastCheckinFailureDefaultUser == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastCheckinFailureDefaultUser);
    }

    public String sampleLastCheckoutFailureStackTrace(String str, String str2) throws SQLException {
        Throwable lastCheckoutFailure = getLastCheckoutFailure(str, str2);
        if (lastCheckoutFailure == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastCheckoutFailure);
    }

    public String sampleLastCheckoutFailureStackTraceDefaultUser() throws SQLException {
        Throwable lastCheckoutFailureDefaultUser = getLastCheckoutFailureDefaultUser();
        if (lastCheckoutFailureDefaultUser == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastCheckoutFailureDefaultUser);
    }

    public String sampleLastConnectionTestFailureStackTrace(String str, String str2) throws SQLException {
        Throwable lastConnectionTestFailure = getLastConnectionTestFailure(str, str2);
        if (lastConnectionTestFailure == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastConnectionTestFailure);
    }

    public String sampleLastConnectionTestFailureStackTraceDefaultUser() throws SQLException {
        Throwable lastConnectionTestFailureDefaultUser = getLastConnectionTestFailureDefaultUser();
        if (lastConnectionTestFailureDefaultUser == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastConnectionTestFailureDefaultUser);
    }

    public String sampleLastIdleTestFailureStackTrace(String str, String str2) throws SQLException {
        Throwable lastIdleTestFailure = getLastIdleTestFailure(str, str2);
        if (lastIdleTestFailure == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastIdleTestFailure);
    }

    public String sampleLastIdleTestFailureStackTraceDefaultUser() throws SQLException {
        Throwable lastIdleTestFailureDefaultUser = getLastIdleTestFailureDefaultUser();
        if (lastIdleTestFailureDefaultUser == null) {
            return null;
        }
        return com.mchange.lang.b.a(lastIdleTestFailureDefaultUser);
    }

    public String sampleStatementCacheStatus(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).j();
    }

    public String sampleStatementCacheStatusDefaultUser() throws SQLException {
        return getPoolManager().O().j();
    }

    public String sampleStatementDestroyerStackTraces() throws SQLException {
        return getPoolManager().g0();
    }

    public String sampleStatementDestroyerStatus() throws SQLException {
        return getPoolManager().h0();
    }

    public String sampleThreadPoolStackTraces() throws SQLException {
        return getPoolManager().p0();
    }

    public String sampleThreadPoolStatus() throws SQLException {
        return getPoolManager().q0();
    }

    @Override // javax.sql.CommonDataSource
    public void setLogWriter(PrintWriter printWriter) throws SQLException {
        assertCpds().setLogWriter(printWriter);
    }

    @Override // javax.sql.CommonDataSource
    public void setLoginTimeout(int i11) throws SQLException {
        assertCpds().setLoginTimeout(i11);
    }

    public void softReset(String str, String str2) throws SQLException {
        assertAuthPool(str, str2).G();
    }

    public void softResetAllUsers() throws SQLException {
        getPoolManager().x0();
    }

    public void softResetDefaultUser() throws SQLException {
        getPoolManager().O().G();
    }

    public abstract String toString(boolean z11);

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T unwrap(Class<T> cls) throws SQLException {
        if (isWrapperForThis(cls)) {
            return this;
        }
        throw new SQLException(this + " is not a wrapper for or implementation of " + cls.getName());
    }

    public int getNumBusyConnections(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).q();
    }

    public int getNumConnections(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).r();
    }

    public int getNumIdleConnections(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).v();
    }

    public int getNumUnclosedOrphanedConnections(String str, String str2) throws SQLException {
        return assertAuthPool(str, str2).x();
    }

    public synchronized void resetPoolManager(boolean z11) {
        i iVar = this.poolManager;
        if (iVar != null) {
            iVar.e(z11);
            this.poolManager = null;
        }
    }

    public Connection getConnection(String str, String str2) throws SQLException {
        return getPoolManager().Q(str, str2).h().getConnection();
    }

    @Override // com.mchange.v2.c3p0.f
    public void close(boolean z11) {
        close();
    }
}
