package c2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import e2.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v1.d f1577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d2.d f1578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f1579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f1580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e2.a f1581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f2.a f1582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f2.a f1583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d2.c f1584i;

    public o(Context context, v1.d dVar, d2.d dVar2, u uVar, Executor executor, e2.a aVar, f2.a aVar2, f2.a aVar3, d2.c cVar) {
        this.f1576a = context;
        this.f1577b = dVar;
        this.f1578c = dVar2;
        this.f1579d = uVar;
        this.f1580e = executor;
        this.f1581f = aVar;
        this.f1582g = aVar2;
        this.f1583h = aVar3;
        this.f1584i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(u1.o oVar) {
        return Boolean.valueOf(this.f1578c.f(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable m(u1.o oVar) {
        return this.f1578c.h(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, u1.o oVar, long j11) {
        this.f1578c.O(iterable);
        this.f1578c.S(oVar, this.f1582g.a() + j11);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.f1578c.B(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.f1584i.b();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            this.f1584i.d(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(u1.o oVar, long j11) {
        this.f1578c.S(oVar, this.f1582g.a() + j11);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(u1.o oVar, int i11) {
        this.f1579d.a(oVar, i11 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(final u1.o oVar, final int i11, Runnable runnable) {
        try {
            try {
                e2.a aVar = this.f1581f;
                final d2.d dVar = this.f1578c;
                Objects.requireNonNull(dVar);
                aVar.a(new a.InterfaceC0460a() { // from class: c2.f
                    @Override // e2.a.InterfaceC0460a
                    public final Object execute() {
                        return Integer.valueOf(dVar.cleanUp());
                    }
                });
                if (k()) {
                    u(oVar, i11);
                } else {
                    this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.g
                        @Override // e2.a.InterfaceC0460a
                        public final Object execute() {
                            return this.f1557a.s(oVar, i11);
                        }
                    });
                }
            } catch (SynchronizationException unused) {
                this.f1579d.a(oVar, i11 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    @VisibleForTesting
    public u1.i j(v1.k kVar) {
        e2.a aVar = this.f1581f;
        final d2.c cVar = this.f1584i;
        Objects.requireNonNull(cVar);
        return kVar.a(u1.i.a().i(this.f1582g.a()).k(this.f1583h.a()).j("GDT_CLIENT_METRICS").h(new u1.h(s1.b.b("proto"), ((y1.a) aVar.a(new a.InterfaceC0460a() { // from class: c2.e
            @Override // e2.a.InterfaceC0460a
            public final Object execute() {
                return cVar.c();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f1576a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    void u(final u1.o oVar, int i11) {
        BackendResponse backendResponseB;
        v1.k kVar = this.f1577b.get(oVar.b());
        long jMax = 0;
        while (true) {
            final long j11 = jMax;
            while (((Boolean) this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.h
                @Override // e2.a.InterfaceC0460a
                public final Object execute() {
                    return this.f1560a.l(oVar);
                }
            })).booleanValue()) {
                final Iterable iterable = (Iterable) this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.i
                    @Override // e2.a.InterfaceC0460a
                    public final Object execute() {
                        return this.f1562a.m(oVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return;
                }
                if (kVar == null) {
                    z1.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                    backendResponseB = BackendResponse.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((d2.k) it.next()).b());
                    }
                    if (oVar.e()) {
                        arrayList.add(j(kVar));
                    }
                    backendResponseB = kVar.b(v1.e.a().b(arrayList).c(oVar.c()).a());
                }
                if (backendResponseB.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.j
                        @Override // e2.a.InterfaceC0460a
                        public final Object execute() {
                            return this.f1564a.n(iterable, oVar, j11);
                        }
                    });
                    this.f1579d.b(oVar, i11 + 1, true);
                    return;
                }
                this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.k
                    @Override // e2.a.InterfaceC0460a
                    public final Object execute() {
                        return this.f1568a.o(iterable);
                    }
                });
                if (backendResponseB.c() == BackendResponse.Status.OK) {
                    jMax = Math.max(j11, backendResponseB.b());
                    if (oVar.e()) {
                        this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.l
                            @Override // e2.a.InterfaceC0460a
                            public final Object execute() {
                                return this.f1570a.p();
                            }
                        });
                    }
                } else if (backendResponseB.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strJ = ((d2.k) it2.next()).b().j();
                        if (map.containsKey(strJ)) {
                            map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                        } else {
                            map.put(strJ, 1);
                        }
                    }
                    this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.m
                        @Override // e2.a.InterfaceC0460a
                        public final Object execute() {
                            return this.f1571a.q(map);
                        }
                    });
                }
            }
            this.f1581f.a(new a.InterfaceC0460a() { // from class: c2.n
                @Override // e2.a.InterfaceC0460a
                public final Object execute() {
                    return this.f1573a.r(oVar, j11);
                }
            });
            return;
        }
    }

    public void v(final u1.o oVar, final int i11, final Runnable runnable) {
        this.f1580e.execute(new Runnable() { // from class: c2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f1551a.t(oVar, i11, runnable);
            }
        });
    }
}
