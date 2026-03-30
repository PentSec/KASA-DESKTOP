package d6;

import com.mchange.v2.util.ResourceClosedException;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: GooGooStatementCache.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final i6.g f74436h = i6.d.e(c.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z5.a f74441e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    j f74443g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap f74438b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    HashMap f74439c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    HashSet f74440d = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashSet f74442f = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f74437a = m();

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f74444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f74445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Connection f74446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object[] f74447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Throwable[] f74448e;

        b(Object[] objArr, Method method, Connection connection, Object[] objArr2, Throwable[] thArr) {
            this.f74444a = objArr;
            this.f74445b = method;
            this.f74446c = connection;
            this.f74447d = objArr2;
            this.f74448e = thArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    this.f74444a[0] = this.f74445b.invoke(this.f74446c, this.f74447d);
                    synchronized (c.this) {
                        c.this.notifyAll();
                    }
                } catch (InvocationTargetException e11) {
                    this.f74448e[0] = e11.getTargetException();
                    synchronized (c.this) {
                        c.this.notifyAll();
                    }
                } catch (Exception e12) {
                    this.f74448e[0] = e12;
                    synchronized (c.this) {
                        c.this.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                synchronized (c.this) {
                    c.this.notifyAll();
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GooGooStatementCache.java */
    private final class C0441c extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        HashSet f74450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        HashMap f74451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        z5.a f74452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f74453f;

        /* JADX INFO: renamed from: d6.c$c$a */
        /* JADX INFO: compiled from: GooGooStatementCache.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f74455a;

            a(Object obj) {
                this.f74455a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (C0441c.this) {
                    Set set = (Set) C0441c.this.f74451d.remove(this.f74455a);
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            com.mchange.v1.db.sql.c.a((PreparedStatement) it.next());
                            it.remove();
                        }
                        C0441c.this.notifyAll();
                    }
                }
            }
        }

        C0441c(z5.a aVar) {
            super(aVar);
            this.f74450c = new HashSet();
            this.f74451d = new HashMap();
            this.f74453f = false;
            this.f74452e = aVar;
        }

        private void l(Object obj) {
            a aVar = new a(obj);
            if (this.f74453f) {
                aVar.run();
            } else {
                this.f74452e.a(aVar);
            }
        }

        private Set m(Object obj) {
            return (Set) this.f74451d.get(obj);
        }

        @Override // d6.c.j
        synchronized void a() {
            this.f74453f = true;
        }

        @Override // d6.c.j
        synchronized int b() {
            return this.f74450c.size();
        }

        @Override // d6.c.j
        synchronized void c(Object obj, Object obj2) {
            if (this.f74453f || !this.f74450c.contains(obj)) {
                i(obj2);
            } else {
                Set setSynchronizedSet = (Set) this.f74451d.get(obj);
                if (setSynchronizedSet == null) {
                    setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                    this.f74451d.put(obj, setSynchronizedSet);
                }
                setSynchronizedSet.add(obj2);
            }
        }

        @Override // d6.c.j
        synchronized int d() {
            return this.f74450c.size();
        }

        @Override // d6.c.j
        synchronized int e() {
            return this.f74451d.keySet().size();
        }

        @Override // d6.c.j
        synchronized int f() {
            int size;
            Iterator it = this.f74451d.keySet().iterator();
            size = 0;
            while (it.hasNext()) {
                Set set = (Set) this.f74451d.get(it.next());
                synchronized (set) {
                    size += set.size();
                }
            }
            return size;
        }

        @Override // d6.c.j
        synchronized boolean h(Connection connection) {
            if (this.f74453f) {
                return true;
            }
            Set setM = m(connection);
            if (setM == null) {
                this.f74450c.add(connection);
                return true;
            }
            int size = setM.size();
            i6.g gVar = c.f74436h;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                c.f74436h.h(cVar, "A connection could not be accepted by the Statement cache because " + size + " cached Statements are still being destroyed.");
            }
            return false;
        }

        @Override // d6.c.j
        synchronized void j(Connection connection) {
            this.f74450c.remove(connection);
            if (((Set) this.f74451d.get(connection)) != null) {
                l(connection);
            }
        }

        @Override // d6.c.j
        synchronized void k(Connection connection) throws InterruptedException {
            if (!this.f74453f) {
                Set setM = m(connection);
                if (setM != null) {
                    i6.g gVar = c.f74436h;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        c.f74436h.h(cVar, "A connection is waiting to be accepted by the Statement cache because " + setM.size() + " cached Statements are still being destroyed.");
                    }
                    while (!setM.isEmpty()) {
                        wait();
                    }
                }
                this.f74450c.add(connection);
            }
        }
    }

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    protected static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map f74457a = new HashMap();

        protected d() {
        }

        public void a(Object obj, Connection connection) {
            Set setF = f(connection);
            if (setF == null) {
                setF = new HashSet();
                this.f74457a.put(connection, setF);
            }
            setF.add(obj);
        }

        public Set b() {
            return this.f74457a.keySet();
        }

        public int c() {
            return this.f74457a.size();
        }

        public int d(Connection connection) {
            Set setF = f(connection);
            if (setF == null) {
                return 0;
            }
            return setF.size();
        }

        public boolean e(Object obj, Connection connection) {
            Set setF = f(connection);
            if (setF == null) {
                return false;
            }
            boolean zRemove = setF.remove(obj);
            if (!setF.isEmpty()) {
                return zRemove;
            }
            this.f74457a.remove(connection);
            return zRemove;
        }

        public Set f(Connection connection) {
            return (Set) this.f74457a.get(connection);
        }
    }

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    protected class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TreeMap f74458a = new TreeMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        HashMap f74459b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f74460c = -1;

        protected e() {
        }

        private Long d() {
            long j11 = this.f74460c + 1;
            this.f74460c = j11;
            return new Long(j11);
        }

        public boolean a(Object obj) {
            return this.f74459b.keySet().contains(obj);
        }

        public boolean b() {
            Object obj;
            if (this.f74458a.isEmpty()) {
                obj = null;
            } else {
                obj = this.f74458a.get((Long) this.f74458a.firstKey());
            }
            if (obj == null) {
                return false;
            }
            d6.e eVar = (d6.e) c.this.f74438b.get(obj);
            if (c.f74436h.f(i6.c.f77863h)) {
                c.f74436h.b("CULLING: " + eVar.f74474b);
            }
            c.this.C(obj, 3);
            if (a(obj)) {
                throw new RuntimeException("Inconsistency!!! Statement culled from deathmarch failed to be removed by removeStatement( ... )!");
            }
            return true;
        }

        public void c(Object obj) {
            if (((Long) this.f74459b.get(obj)) != null) {
                throw new RuntimeException("Internal inconsistency: A statement is being double-deathmatched. no checked-out statements should be in a deathmarch already; no already checked-in statement should be deathmarched!");
            }
            Long lD = d();
            this.f74459b.put(obj, lD);
            this.f74458a.put(lD, obj);
        }

        public void e(Object obj) {
            Long l11 = (Long) this.f74459b.remove(obj);
            if (l11 == null) {
                throw new RuntimeException("Internal inconsistency: A (not new) checking-out statement is not in deathmarch.");
            }
            this.f74458a.remove(l11);
        }
    }

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    protected final class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map f74462b = new HashMap();

        protected f() {
        }

        @Override // d6.c.d
        public void a(Object obj, Connection connection) {
            super.a(obj, connection);
            if (((e) this.f74462b.get(connection)) == null) {
                this.f74462b.put(connection, c.this.new e());
            }
        }

        @Override // d6.c.d
        public boolean e(Object obj, Connection connection) {
            boolean zE = super.e(obj, connection);
            if (zE && f(connection) == null) {
                this.f74462b.remove(connection);
            }
            return zE;
        }

        public e g(Connection connection) {
            return (e) this.f74462b.get(connection);
        }
    }

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        HashSet f74465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinkedList f74466b;

        private h() {
            this.f74465a = new HashSet();
            this.f74466b = new LinkedList();
        }
    }

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    protected static final class i extends d {
        protected i() {
        }
    }

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    private abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        z5.a f74467a;

        /* JADX INFO: compiled from: GooGooStatementCache.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f74469a;

            a(Object obj) {
                this.f74469a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mchange.v1.db.sql.c.a((PreparedStatement) this.f74469a);
            }
        }

        j(z5.a aVar) {
            this.f74467a = aVar;
        }

        abstract void a();

        abstract int b();

        abstract void c(Object obj, Object obj2);

        abstract int d();

        abstract int e();

        abstract int f();

        final void g(Object obj) {
            com.mchange.v1.db.sql.c.a((PreparedStatement) obj);
        }

        abstract boolean h(Connection connection);

        final void i(Object obj) {
            this.f74467a.a(new a(obj));
        }

        abstract void j(Connection connection);

        abstract void k(Connection connection) throws InterruptedException;
    }

    public c(z5.a aVar, z5.a aVar2) {
        this.f74441e = aVar;
        this.f74443g = aVar2 != null ? new C0441c(aVar2) : new g(aVar);
    }

    private boolean A(d6.e eVar, Object obj) {
        LinkedList linkedListH = h(eVar);
        boolean zRemove = linkedListH.remove(obj);
        if (linkedListH.isEmpty() && w(eVar).isEmpty()) {
            this.f74439c.remove(eVar);
        }
        return zRemove;
    }

    private boolean B(d6.e eVar, Object obj) {
        HashSet hashSetW = w(eVar);
        boolean zRemove = hashSetW.remove(obj);
        if (hashSetW.isEmpty() && h(eVar).isEmpty()) {
            this.f74439c.remove(eVar);
        }
        return zRemove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(Object obj, int i11) {
        synchronized (this.f74442f) {
            if (this.f74442f.contains(obj)) {
                return;
            }
            this.f74442f.add(obj);
            d6.e eVar = (d6.e) this.f74438b.remove(obj);
            B(eVar, obj);
            Connection connection = eVar.f74473a;
            if (!this.f74440d.contains(obj)) {
                D(obj, connection);
                A(eVar, obj);
                if ((i11 & 1) != 0) {
                    this.f74443g.c(connection, obj);
                }
            } else {
                this.f74440d.remove(obj);
                if ((i11 & 2) != 0) {
                    this.f74443g.c(connection, obj);
                }
            }
            if (!this.f74437a.e(obj, connection)) {
                i6.g gVar = f74436h;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, this + " removed a statement that apparently wasn't in a statement set!!!", new Exception("LOG STACK TRACE"));
                }
            }
            synchronized (this.f74442f) {
                this.f74442f.remove(obj);
            }
        }
    }

    private String E() {
        int iL = l();
        int size = this.f74440d.size();
        int iC = this.f74437a.c();
        int size2 = this.f74439c.size();
        StringBuffer stringBuffer = new StringBuffer(255);
        stringBuffer.append(getClass().getName());
        stringBuffer.append(" stats -- ");
        stringBuffer.append("total size: ");
        stringBuffer.append(iL);
        stringBuffer.append("; checked out: ");
        stringBuffer.append(size);
        stringBuffer.append("; num connections: ");
        stringBuffer.append(iC);
        int iB = this.f74443g.b();
        if (iB >= 0) {
            stringBuffer.append("; num connections in use: ");
            stringBuffer.append(iB);
        }
        stringBuffer.append("; num keys: ");
        stringBuffer.append(size2);
        return stringBuffer.toString();
    }

    private Object c(Connection connection, Method method, Object[] objArr) throws SQLException {
        Object obj;
        try {
            Object[] objArr2 = new Object[1];
            Throwable[] thArr = new Throwable[1];
            this.f74441e.a(new b(objArr2, method, connection, objArr, thArr));
            while (true) {
                obj = objArr2[0];
                if (obj != null || thArr[0] != null) {
                    break;
                }
                wait();
            }
            if (thArr[0] == null) {
                return obj;
            }
            throw new SQLException("A problem occurred while trying to acquire a cached PreparedStatement in a background thread.", thArr[0]);
        } catch (InterruptedException e11) {
            throw n6.a.d(e11);
        }
    }

    private void e(d6.e eVar, Connection connection, Object obj) {
        this.f74438b.put(obj, eVar);
        if (w(eVar) == null) {
            this.f74439c.put(eVar, new h());
        } else {
            i6.g gVar = f74436h;
            if (gVar.f(i6.c.f77864i)) {
                gVar.info("Multiply-cached PreparedStatement: " + eVar.f74474b);
            }
            if (gVar.f(i6.c.f77861f)) {
                gVar.e("(The same statement has already been prepared by this Connection, and that other instance has not yet been closed, so the statement pool has to prepare a second PreparedStatement object rather than reusing the previously-cached Statement. The new Statement will be cached, in case you frequently need multiple copies of this Statement.)");
            }
        }
        w(eVar).add(obj);
        this.f74437a.a(obj, connection);
        i6.g gVar2 = f74436h;
        if (gVar2.f(i6.c.f77863h)) {
            gVar2.b("cxnStmtMgr.statementSet( " + connection + " ).size(): " + this.f74437a.f(connection).size());
        }
        this.f74440d.add(obj);
    }

    private LinkedList h(d6.e eVar) {
        h hVarV = v(eVar);
        if (hVarV == null) {
            return null;
        }
        return hVarV.f74466b;
    }

    private h v(d6.e eVar) {
        return (h) this.f74439c.get(eVar);
    }

    private HashSet w(d6.e eVar) {
        h hVarV = v(eVar);
        if (hVarV == null) {
            return null;
        }
        return hVarV.f74465a;
    }

    private boolean x(Object obj) {
        return this.f74438b.keySet().contains(obj);
    }

    private void z(PreparedStatement preparedStatement) throws Exception {
        preparedStatement.clearParameters();
        preparedStatement.clearBatch();
    }

    abstract void D(Object obj, Connection connection);

    public boolean F(Connection connection) {
        return this.f74443g.h(connection);
    }

    public void G(Connection connection) {
        this.f74443g.j(connection);
    }

    public void H(Connection connection) throws InterruptedException {
        this.f74443g.k(connection);
    }

    abstract void d(Object obj, Connection connection);

    public synchronized void f(Connection connection) throws SQLException {
        Set setF = this.f74437a.f(connection);
        if (setF != null) {
            for (Object obj : setF) {
                if (this.f74440d.contains(obj)) {
                    g(obj);
                }
            }
        }
        i6.g gVar = f74436h;
        i6.c cVar = i6.c.f77863h;
        if (gVar.f(cVar)) {
            gVar.h(cVar, "checkinAll(): " + E());
        }
    }

    public synchronized void g(Object obj) throws SQLException {
        HashSet hashSet = this.f74440d;
        if (hashSet == null) {
            this.f74443g.g(obj);
            return;
        }
        if (!hashSet.remove(obj)) {
            if (!x(obj)) {
                this.f74443g.i(obj);
            }
            return;
        }
        try {
            z((PreparedStatement) obj);
            d6.e eVar = (d6.e) this.f74438b.get(obj);
            if (eVar == null) {
                throw new RuntimeException("Internal inconsistency: A checked-out statement has no key associated with it!");
            }
            h(eVar).add(obj);
            d(obj, eVar.f74473a);
            i6.g gVar = f74436h;
            if (gVar.f(i6.c.f77863h)) {
                gVar.b("checkinStatement(): " + E());
            }
        } catch (Exception e11) {
            i6.g gVar2 = f74436h;
            i6.c cVar = i6.c.f77864i;
            if (gVar2.f(cVar)) {
                gVar2.i(cVar, "Problem with checked-in Statement, discarding.", e11);
            }
            this.f74440d.add(obj);
            C(obj, 3);
        }
    }

    public synchronized Object i(Connection connection, Method method, Object[] objArr) throws SQLException, ResourceClosedException {
        Object objC;
        try {
            d6.e eVarB = d6.e.b(connection, method, objArr);
            LinkedList linkedListH = h(eVarB);
            if (linkedListH == null || linkedListH.isEmpty()) {
                objC = c(connection, method, objArr);
                if (y(connection)) {
                    e(eVarB, connection, objC);
                }
            } else {
                f74436h.b(getClass().getName() + " ----> CACHE HIT");
                objC = linkedListH.get(0);
                linkedListH.remove(0);
                if (!this.f74440d.add(objC)) {
                    throw new RuntimeException("Internal inconsistency: Checking out a statement marked as already checked out!");
                }
                D(objC, connection);
            }
            i6.g gVar = f74436h;
            if (gVar.f(i6.c.f77863h)) {
                gVar.b("checkoutStatement: " + E());
            }
        } catch (NullPointerException e11) {
            if (this.f74440d != null) {
                throw e11;
            }
            i6.g gVar2 = f74436h;
            i6.c cVar = i6.c.f77861f;
            if (gVar2.f(cVar)) {
                gVar2.i(cVar, "A client attempted to work with a closed Statement cache, provoking a NullPointerException. c3p0 recovers, but this should be rare.", e11);
            }
            throw new ResourceClosedException(e11);
        }
        return objC;
    }

    public synchronized void j() throws SQLException {
        if (u()) {
            i6.g gVar = f74436h;
            i6.c cVar = i6.c.f77861f;
            if (gVar.f(cVar)) {
                gVar.i(cVar, this + ": duplicate call to close() [not harmful! -- debug only!]", new Exception("DUPLICATE CLOSE DEBUG STACK TRACE."));
            }
        } else {
            Iterator it = this.f74438b.keySet().iterator();
            while (it.hasNext()) {
                this.f74443g.g(it.next());
            }
            this.f74443g.a();
            this.f74437a = null;
            this.f74438b = null;
            this.f74439c = null;
            this.f74440d = null;
        }
    }

    public void k(Connection connection) throws SQLException {
        HashSet hashSet;
        if (u()) {
            return;
        }
        i6.g gVar = f74436h;
        i6.c cVar = i6.c.f77863h;
        if (gVar.f(cVar)) {
            gVar.h(cVar, "ENTER METHOD: closeAll( " + connection + " )! -- num_connections: " + this.f74437a.c());
        }
        synchronized (this) {
            Set setF = this.f74437a.f(connection);
            if (setF != null) {
                hashSet = new HashSet(setF);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C(it.next(), 0);
                }
            } else {
                hashSet = null;
            }
        }
        if (hashSet != null) {
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                this.f74443g.g(it2.next());
            }
        }
        i6.g gVar2 = f74436h;
        if (gVar2.f(i6.c.f77863h)) {
            gVar2.b("closeAll(): " + E());
        }
    }

    final int l() {
        return this.f74438b.size();
    }

    abstract d m();

    public synchronized String n() {
        if (u()) {
            return this + "status: Closed.";
        }
        StringWriter stringWriter = new StringWriter(2048);
        g6.a aVar = new g6.a(stringWriter);
        try {
            aVar.c(this);
            aVar.k(" status:");
            aVar.l();
            aVar.k("core stats:");
            aVar.l();
            aVar.d("num cached statements: ");
            aVar.i(l());
            aVar.d("num cached statements in use: ");
            aVar.i(this.f74440d.size());
            aVar.d("num connections with cached statements: ");
            aVar.i(this.f74437a.c());
            aVar.a();
            aVar.k("cached statement dump:");
            aVar.l();
            for (Connection connection : this.f74437a.b()) {
                aVar.c(connection);
                aVar.g(':');
                aVar.l();
                Iterator it = this.f74437a.f(connection).iterator();
                while (it.hasNext()) {
                    aVar.j(it.next());
                }
                aVar.a();
            }
            aVar.a();
            aVar.a();
            return stringWriter.toString();
        } catch (IOException e11) {
            i6.g gVar = f74436h;
            i6.c cVar = i6.c.f77866k;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "Huh? We've seen an IOException writing to s StringWriter?!", e11);
            }
            return e11.toString();
        }
    }

    public synchronized int o() {
        return u() ? -1 : this.f74437a.c();
    }

    public synchronized int p() {
        return u() ? -1 : l();
    }

    public synchronized int q() {
        return u() ? -1 : this.f74440d.size();
    }

    public int r() {
        return this.f74443g.d();
    }

    public int s() {
        return this.f74443g.e();
    }

    public int t() {
        return this.f74443g.f();
    }

    public synchronized boolean u() {
        return this.f74437a == null;
    }

    abstract boolean y(Connection connection);

    /* JADX INFO: compiled from: GooGooStatementCache.java */
    private final class g extends j {
        g(z5.a aVar) {
            super(aVar);
        }

        @Override // d6.c.j
        int b() {
            return -1;
        }

        @Override // d6.c.j
        void c(Object obj, Object obj2) {
            i(obj2);
        }

        @Override // d6.c.j
        int d() {
            return -1;
        }

        @Override // d6.c.j
        int e() {
            return -1;
        }

        @Override // d6.c.j
        int f() {
            return -1;
        }

        @Override // d6.c.j
        boolean h(Connection connection) {
            return true;
        }

        @Override // d6.c.j
        void j(Connection connection) {
        }

        @Override // d6.c.j
        void k(Connection connection) throws InterruptedException {
        }

        @Override // d6.c.j
        void a() {
        }
    }
}
