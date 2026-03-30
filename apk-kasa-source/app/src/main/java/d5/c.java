package d5;

import com.jayway.jsonpath.EvaluationListener;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.PathNotFoundException;
import com.jayway.jsonpath.internal.EvaluationAbortException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import x4.g;

/* JADX INFO: compiled from: EvaluationContextImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements x4.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final EvaluationAbortException f74408j = new EvaluationAbortException();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w4.a f74409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f74410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f74411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x4.e f74412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f74413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<x4.f> f74414f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f74416h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<x4.e, Object> f74415g = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f74417i = 0;

    /* JADX INFO: compiled from: EvaluationContextImpl.java */
    private class b implements EvaluationListener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f74418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f74419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f74420c;

        private b(int i11, String str, Object obj) {
            this.f74418a = i11;
            this.f74419b = str;
            this.f74420c = obj;
        }
    }

    public c(x4.e eVar, Object obj, w4.a aVar, boolean z11) {
        g.g(eVar, "path can not be null", new Object[0]);
        g.g(obj, "root can not be null", new Object[0]);
        g.g(aVar, "configuration can not be null", new Object[0]);
        this.f74416h = z11;
        this.f74412d = eVar;
        this.f74413e = obj;
        this.f74409a = aVar;
        this.f74410b = aVar.h().b();
        this.f74411c = aVar.h().b();
        this.f74414f = new ArrayList();
    }

    @Override // x4.c
    public <T> T a(boolean z11) {
        if (!this.f74412d.a()) {
            return (T) this.f74410b;
        }
        if (this.f74417i != 0) {
            int iK = e().k(this.f74410b);
            T t11 = iK > 0 ? (T) e().e(this.f74410b, iK - 1) : null;
            return (t11 == null || !z11) ? t11 : (T) e().i(t11);
        }
        throw new PathNotFoundException("No results for path: " + this.f74412d.toString());
    }

    public void b(String str, x4.f fVar, Object obj) {
        if (this.f74416h) {
            this.f74414f.add(fVar);
        }
        this.f74409a.h().d(this.f74410b, this.f74417i, obj);
        this.f74409a.h().d(this.f74411c, this.f74417i, str);
        this.f74417i++;
        if (configuration().f().isEmpty()) {
            return;
        }
        int i11 = this.f74417i - 1;
        Iterator<EvaluationListener> it = configuration().f().iterator();
        while (it.hasNext()) {
            if (EvaluationListener.EvaluationContinuation.ABORT == it.next().a(new b(i11, str, obj))) {
                throw f74408j;
            }
        }
    }

    public HashMap<x4.e, Object> c() {
        return this.f74415g;
    }

    @Override // x4.c
    public w4.a configuration() {
        return this.f74409a;
    }

    public boolean d() {
        return this.f74416h;
    }

    public f5.c e() {
        return this.f74409a.h();
    }

    public Set<Option> f() {
        return this.f74409a.g();
    }

    public Object g() {
        return this.f74413e;
    }

    @Override // x4.c
    public <T> T getPath() {
        if (this.f74417i != 0) {
            return (T) this.f74411c;
        }
        throw new PathNotFoundException("No results for path: " + this.f74412d.toString());
    }

    @Override // x4.c
    public <T> T getValue() {
        return (T) a(true);
    }
}
