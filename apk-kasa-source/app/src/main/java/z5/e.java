package z5;

import com.mchange.v2.util.ResourceClosedException;
import i6.g;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: ThreadPoolAsynchronousRunner.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements z5.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final g f93590p = i6.d.e(e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f93591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f93592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f93593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f93594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f93595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    HashSet f93596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    HashSet f93597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LinkedList f93598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Random f93599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Timer f93600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f93601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    TimerTask f93602l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    TimerTask f93603m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Map f93604n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f93605o;

    /* JADX INFO: compiled from: ThreadPoolAsynchronousRunner.java */
    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LinkedList f93606a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinkedList f93607b = null;

        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            boolean z11;
            synchronized (e.this) {
                if (e.this.f93598h.size() == 0) {
                    this.f93606a = null;
                    g gVar = e.f93590p;
                    i6.c cVar = i6.c.f77863h;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, this + " -- Running DeadlockDetector[Exiting. No pending tasks.]");
                    }
                    return;
                }
                this.f93607b = (LinkedList) e.this.f93598h.clone();
                g gVar2 = e.f93590p;
                i6.c cVar2 = i6.c.f77863h;
                if (gVar2.f(cVar2)) {
                    gVar2.h(cVar2, this + " -- Running DeadlockDetector[last->" + this.f93606a + ",current->" + this.f93607b + ']');
                }
                if (this.f93607b.equals(this.f93606a)) {
                    z11 = true;
                    if (gVar2.f(i6.c.f77867l)) {
                        gVar2.a(this + " -- APPARENT DEADLOCK!!! Creating emergency threads for unassigned pending tasks!");
                        StringWriter stringWriter = new StringWriter(4096);
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        printWriter.print(this);
                        printWriter.println(" -- APPARENT DEADLOCK!!! Complete Status: ");
                        printWriter.print(e.this.m(1));
                        printWriter.println("Pool thread stack traces:");
                        String strP = e.this.p(1);
                        if (strP == null) {
                            printWriter.println("\t[Stack traces of deadlocked task threads not available.]");
                        } else {
                            printWriter.print(strP);
                        }
                        printWriter.flush();
                        gVar2.a(stringWriter.toString());
                        printWriter.close();
                    }
                    if (gVar2.f(cVar2)) {
                        StringWriter stringWriter2 = new StringWriter(4096);
                        PrintWriter printWriter2 = new PrintWriter(stringWriter2);
                        printWriter2.print(this);
                        printWriter2.println(" -- APPARENT DEADLOCK extra info, full JVM thread dump: ");
                        String strK = e.this.k(1);
                        if (strK == null) {
                            printWriter2.println("\t[Full JVM thread dump not available.]");
                        } else {
                            printWriter2.print(strK);
                        }
                        printWriter2.flush();
                        gVar2.b(stringWriter2.toString());
                        printWriter2.close();
                    }
                    e.this.u();
                } else {
                    z11 = false;
                }
                if (z11) {
                    z5.d dVar = new z5.d(10, e.this.f93593c);
                    Iterator it = this.f93607b.iterator();
                    while (it.hasNext()) {
                        dVar.a((Runnable) it.next());
                    }
                    dVar.close(false);
                    this.f93606a = null;
                } else {
                    this.f93606a = this.f93607b;
                }
                this.f93607b = null;
            }
        }
    }

    /* JADX INFO: compiled from: ThreadPoolAsynchronousRunner.java */
    class b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f93609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Thread f93610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f93611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f93612d = null;

        b(c cVar) {
            this.f93609a = cVar;
            this.f93610b = cVar;
            this.f93611c = cVar.toString();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String strValueOf;
            String str = this.f93612d;
            if (str == null) {
                if (this.f93609a != null) {
                    synchronized (e.this) {
                        strValueOf = String.valueOf(this.f93609a.c());
                    }
                    str = strValueOf;
                } else {
                    str = "Unknown task?!";
                }
            }
            g gVar = e.f93590p;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.a("A task has exceeded the maximum allowable task time. Will interrupt() thread [" + this.f93611c + "], with current task: " + str);
            }
            this.f93610b.interrupt();
            if (gVar.f(cVar)) {
                gVar.a("Thread [" + this.f93611c + "] interrupted.");
            }
        }
    }

    /* JADX INFO: compiled from: ThreadPoolAsynchronousRunner.java */
    class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f93614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f93615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f93616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TimerTask f93617d = null;

        c(int i11, boolean z11) {
            StringBuilder sb2 = new StringBuilder();
            String str = e.this.f93605o;
            sb2.append(str == null ? getClass().getName() : str);
            sb2.append("-#");
            sb2.append(i11);
            setName(sb2.toString());
            setDaemon(z11);
            this.f93616c = i11;
        }

        private void a() {
            this.f93617d.cancel();
            this.f93617d = null;
        }

        private void e() {
            e.this.f93600j.purge();
            g gVar = e.f93590p;
            i6.c cVar = i6.c.f77862g;
            if (gVar.f(cVar)) {
                gVar.h(cVar, getClass().getName() + " -- PURGING TIMER");
            }
        }

        private void f() {
            b bVar = e.this.new b(this);
            this.f93617d = bVar;
            e.this.f93600j.schedule(bVar, r1.f93593c);
        }

        void b() {
            this.f93615b = true;
        }

        Runnable c() {
            return this.f93614a;
        }

        public int d() {
            return this.f93616c;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long jNextLong = e.this.f93599i.nextLong();
            while (true) {
                try {
                    try {
                        synchronized (e.this) {
                            while (!this.f93615b && e.this.f93598h.size() == 0) {
                                e.this.wait(5000L);
                            }
                            if (this.f93615b) {
                                break;
                            }
                            if (!e.this.f93597g.remove(this)) {
                                throw new InternalError("An unavailable PoolThread tried to check itself out!!!");
                            }
                            Runnable runnable = (Runnable) e.this.f93598h.remove(0);
                            this.f93614a = runnable;
                            try {
                                try {
                                    if (e.this.f93593c > 0) {
                                        f();
                                    }
                                    runnable.run();
                                    if (this.f93617d != null) {
                                        a();
                                        long j11 = jNextLong ^ (jNextLong << 21);
                                        long j12 = j11 ^ (j11 >>> 35);
                                        jNextLong = j12 ^ (j12 << 4);
                                        if (jNextLong % 500 == 0) {
                                            e();
                                        }
                                    }
                                    synchronized (e.this) {
                                        if (!this.f93615b) {
                                            HashSet hashSet = e.this.f93597g;
                                            if (hashSet != null && !hashSet.add(this)) {
                                                throw new InternalError("An apparently available PoolThread tried to check itself in!!!");
                                            }
                                            this.f93614a = null;
                                        }
                                    }
                                    break;
                                } catch (Throwable th2) {
                                    if (this.f93617d != null) {
                                        a();
                                        long j13 = jNextLong ^ (jNextLong << 21);
                                        long j14 = j13 ^ (j13 >>> 35);
                                        if ((j14 ^ (j14 << 4)) % 500 == 0) {
                                            e();
                                        }
                                    }
                                    synchronized (e.this) {
                                        if (!this.f93615b) {
                                            HashSet hashSet2 = e.this.f93597g;
                                            if (hashSet2 != null && !hashSet2.add(this)) {
                                                throw new InternalError("An apparently available PoolThread tried to check itself in!!!");
                                            }
                                            this.f93614a = null;
                                            throw th2;
                                        }
                                    }
                                }
                            } catch (RuntimeException e11) {
                                g gVar = e.f93590p;
                                i6.c cVar = i6.c.f77867l;
                                if (gVar.f(cVar)) {
                                    gVar.i(cVar, this + " -- caught unexpected Exception while executing posted task.", e11);
                                }
                                if (this.f93617d != null) {
                                    a();
                                    long j15 = jNextLong ^ (jNextLong << 21);
                                    long j16 = j15 ^ (j15 >>> 35);
                                    jNextLong = j16 ^ (j16 << 4);
                                    if (jNextLong % 500 == 0) {
                                        e();
                                    }
                                }
                                synchronized (e.this) {
                                    if (this.f93615b) {
                                        synchronized (e.this) {
                                            e.this.v(this);
                                        }
                                        return;
                                    } else {
                                        HashSet hashSet3 = e.this.f93597g;
                                        if (hashSet3 != null && !hashSet3.add(this)) {
                                            throw new InternalError("An apparently available PoolThread tried to check itself in!!!");
                                        }
                                        this.f93614a = null;
                                    }
                                }
                            }
                        }
                    } catch (Error e12) {
                        g gVar2 = e.f93590p;
                        i6.c cVar2 = i6.c.f77867l;
                        if (gVar2.f(cVar2)) {
                            gVar2.i(cVar2, "An Error forced the closing of " + this + ". Will attempt to reconstruct, but this might mean that something bad is happening.", e12);
                        }
                        throw e12;
                    } catch (InterruptedException unused) {
                        synchronized (e.this) {
                            e.this.v(this);
                            return;
                        }
                    } catch (RuntimeException e13) {
                        g gVar3 = e.f93590p;
                        i6.c cVar3 = i6.c.f77867l;
                        if (gVar3.f(cVar3)) {
                            gVar3.i(cVar3, "An unexpected RuntimException is implicated in the closing of " + this, e13);
                        }
                        throw e13;
                    }
                } catch (Throwable th3) {
                    synchronized (e.this) {
                        e.this.v(this);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: ThreadPoolAsynchronousRunner.java */
    class d extends TimerTask {
        d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (e.this) {
                e.this.t();
            }
        }
    }

    private e(int i11, boolean z11, int i12, int i13, int i14, Timer timer, boolean z12, String str) {
        this.f93599i = new Random();
        this.f93602l = new a();
        this.f93603m = null;
        this.f93604n = new HashMap();
        this.f93594d = i11;
        this.f93595e = z11;
        this.f93593c = i12;
        this.f93591a = i13;
        this.f93592b = i14;
        this.f93600j = timer;
        this.f93601k = z12;
        this.f93605o = str;
        u();
        long j11 = i13;
        timer.schedule(this.f93602l, j11, j11);
    }

    private void h() {
        if (this.f93603m == null) {
            g gVar = f93590p;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e("Apparently some threads have been replaced. Replacement thread processing enabled.");
            }
            d dVar = new d();
            this.f93603m = dVar;
            long j11 = this.f93592b / 4;
            this.f93600j.schedule(dVar, j11, j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String k(int i11) {
        try {
            Map map = (Map) Thread.class.getMethod("getAllStackTraces", null).invoke(null, null);
            StringWriter stringWriter = new StringWriter(2048);
            g6.a aVar = new g6.a(stringWriter);
            for (int i12 = 0; i12 < i11; i12++) {
                aVar.l();
            }
            for (Map.Entry entry : map.entrySet()) {
                s(aVar, entry.getKey(), (Object[]) entry.getValue());
            }
            for (int i13 = 0; i13 < i11; i13++) {
                aVar.a();
            }
            aVar.flush();
            String string = stringWriter.toString();
            aVar.close();
            return string;
        } catch (NoSuchMethodException unused) {
            g gVar = f93590p;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e(this + ": JVM stack traces unavailable because this is a pre-Java 1.5 VM.");
            }
            return null;
        } catch (Exception e11) {
            g gVar2 = f93590p;
            i6.c cVar = i6.c.f77861f;
            if (gVar2.f(cVar)) {
                gVar2.i(cVar, this + ": An Exception occurred while trying to extract PoolThread stack traces.", e11);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m(int i11) {
        try {
            StringWriter stringWriter = new StringWriter(2048);
            g6.a aVar = new g6.a(stringWriter);
            for (int i12 = 0; i12 < i11; i12++) {
                aVar.l();
            }
            HashSet hashSet = this.f93596f;
            if (hashSet == null) {
                aVar.d("[");
                aVar.c(this);
                aVar.k(" closed.]");
            } else {
                HashSet<c> hashSet2 = (HashSet) hashSet.clone();
                hashSet2.removeAll(this.f93597g);
                aVar.d("Managed Threads: ");
                aVar.i(this.f93596f.size());
                aVar.d("Active Threads: ");
                aVar.i(hashSet2.size());
                aVar.k("Active Tasks: ");
                aVar.l();
                for (c cVar : hashSet2) {
                    aVar.j(cVar.c());
                    aVar.l();
                    aVar.d("on thread: ");
                    aVar.k(cVar.getName());
                    aVar.a();
                }
                aVar.a();
                aVar.k("Pending Tasks: ");
                aVar.l();
                int size = this.f93598h.size();
                for (int i13 = 0; i13 < size; i13++) {
                    aVar.j(this.f93598h.get(i13));
                }
                aVar.a();
            }
            for (int i14 = 0; i14 < i11; i14++) {
                aVar.a();
            }
            aVar.flush();
            String string = stringWriter.toString();
            aVar.close();
            return string;
        } catch (IOException e11) {
            g gVar = f93590p;
            i6.c cVar2 = i6.c.f77867l;
            if (gVar.f(cVar2)) {
                gVar.i(cVar2, "Huh? An IOException when working with a StringWriter?!?", e11);
            }
            throw new RuntimeException("Huh? An IOException when working with a StringWriter?!? " + e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String p(int i11) {
        if (this.f93596f == null) {
            return null;
        }
        try {
            Method method = Thread.class.getMethod("getStackTrace", null);
            StringWriter stringWriter = new StringWriter(2048);
            g6.a aVar = new g6.a(stringWriter);
            for (int i12 = 0; i12 < i11; i12++) {
                aVar.l();
            }
            for (Object obj : this.f93596f) {
                s(aVar, obj, (Object[]) method.invoke(obj, null));
            }
            for (int i13 = 0; i13 < i11; i13++) {
                aVar.a();
            }
            aVar.flush();
            String string = stringWriter.toString();
            aVar.close();
            return string;
        } catch (NoSuchMethodException unused) {
            g gVar = f93590p;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e(this + ": stack traces unavailable because this is a pre-Java 1.5 VM.");
            }
            return null;
        } catch (Exception e11) {
            g gVar2 = f93590p;
            i6.c cVar = i6.c.f77861f;
            if (gVar2.f(cVar)) {
                gVar2.i(cVar, this + ": An Exception occurred while trying to extract PoolThread stack traces.", e11);
            }
            return null;
        }
    }

    private void s(g6.a aVar, Object obj, Object[] objArr) throws IOException {
        aVar.j(obj);
        aVar.l();
        for (Object obj2 : objArr) {
            aVar.j(obj2);
        }
        aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = this.f93604n.keySet().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (!cVar.isAlive()) {
                it.remove();
            } else if (jCurrentTimeMillis - ((Date) this.f93604n.get(cVar)).getTime() > this.f93592b) {
                g gVar = f93590p;
                i6.c cVar2 = i6.c.f77867l;
                if (gVar.f(cVar2)) {
                    gVar.h(cVar2, "Task " + cVar.c() + " (in deadlocked PoolThread) failed to complete in maximum time " + this.f93592b + "ms. Trying interrupt().");
                }
                cVar.interrupt();
                it.remove();
            }
            if (this.f93604n.isEmpty()) {
                w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.f93596f != null) {
            Date date = new Date();
            for (c cVar : this.f93596f) {
                cVar.b();
                this.f93604n.put(cVar, date);
                h();
            }
        }
        this.f93596f = new HashSet();
        this.f93597g = new HashSet();
        this.f93598h = new LinkedList();
        for (int i11 = 0; i11 < this.f93594d; i11++) {
            c cVar2 = new c(i11, this.f93595e);
            this.f93596f.add(cVar2);
            this.f93597g.add(cVar2);
            cVar2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(c cVar) {
        HashSet hashSet = this.f93596f;
        if (hashSet == null || !hashSet.contains(cVar)) {
            return;
        }
        this.f93596f.remove(cVar);
        this.f93597g.remove(cVar);
        c cVar2 = new c(cVar.d(), this.f93595e);
        this.f93596f.add(cVar2);
        this.f93597g.add(cVar2);
        cVar2.start();
    }

    private void w() {
        TimerTask timerTask = this.f93603m;
        if (timerTask != null) {
            timerTask.cancel();
            this.f93603m = null;
            g gVar = f93590p;
            if (gVar.f(i6.c.f77861f)) {
                gVar.e("Apparently all replaced threads have either completed their tasks or been interrupted(). Replacement thread processing cancelled.");
            }
        }
    }

    @Override // z5.a
    public synchronized void a(Runnable runnable) {
        try {
            this.f93598h.add(runnable);
            notifyAll();
            g gVar = f93590p;
            i6.c cVar = i6.c.f77863h;
            if (gVar.f(cVar)) {
                gVar.h(cVar, this + ": Adding task to queue -- " + runnable);
            }
        } catch (NullPointerException e11) {
            g gVar2 = f93590p;
            i6.c cVar2 = i6.c.f77861f;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "NullPointerException while posting Runnable -- Probably we're closed.", e11);
            }
            throw new ResourceClosedException("Attempted to use a ThreadPoolAsynchronousRunner in a closed or broken state.");
        }
    }

    @Override // z5.a
    public void close(boolean z11) {
        synchronized (this) {
            if (this.f93596f == null) {
                return;
            }
            this.f93602l.cancel();
            if (this.f93601k) {
                this.f93600j.cancel();
            }
            this.f93600j = null;
            for (c cVar : this.f93596f) {
                cVar.b();
                if (z11) {
                    cVar.interrupt();
                }
            }
            this.f93596f = null;
            if (!z11) {
                Iterator it = this.f93598h.iterator();
                while (it.hasNext()) {
                    new Thread((Runnable) it.next()).start();
                    it.remove();
                }
            }
            this.f93597g = null;
            this.f93598h = null;
        }
    }

    public synchronized int i() {
        return this.f93596f.size() - this.f93597g.size();
    }

    public synchronized int j() {
        return this.f93597g.size();
    }

    public synchronized String l() {
        return m(0);
    }

    public synchronized int n() {
        return this.f93598h.size();
    }

    public synchronized String o() {
        return p(0);
    }

    public synchronized String q() {
        return l();
    }

    public synchronized int r() {
        return this.f93596f.size();
    }

    private e(int i11, boolean z11, int i12, int i13, int i14, Timer timer, boolean z12) {
        this(i11, z11, i12, i13, i14, timer, z12, null);
    }

    public e(int i11, boolean z11, int i12, int i13, int i14, Timer timer, String str) {
        this(i11, z11, i12, i13, i14, timer, false, str);
    }

    public e(int i11, boolean z11, Timer timer, String str) {
        this(i11, z11, 0, 10000, 60000, timer, false, str);
    }

    public e(int i11, boolean z11) {
        this(i11, z11, 0, 10000, 60000, new Timer(true), true);
    }

    @Override // z5.a
    public void close() {
        close(true);
    }
}
