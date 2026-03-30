package d5;

import com.jayway.jsonpath.internal.EvaluationAbortException;
import com.jayway.jsonpath.internal.path.g;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CompiledPath.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements x4.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f74405c = LoggerFactory.getLogger((Class<?>) b.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f74406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f74407b;

    public b(g gVar, boolean z11) {
        this.f74406a = gVar;
        this.f74407b = z11;
    }

    @Override // x4.e
    public boolean a() {
        return this.f74406a.h();
    }

    @Override // x4.e
    public boolean b() {
        return this.f74407b;
    }

    @Override // x4.e
    public boolean c() {
        return this.f74406a.p();
    }

    @Override // x4.e
    public x4.c d(Object obj, Object obj2, w4.a aVar) {
        return e(obj, obj2, aVar, false);
    }

    public x4.c e(Object obj, Object obj2, w4.a aVar, boolean z11) {
        Logger logger = f74405c;
        if (logger.isDebugEnabled()) {
            logger.debug("Evaluating path: {}", toString());
        }
        c cVar = new c(this, obj2, aVar, z11);
        try {
            this.f74406a.b("", cVar.d() ? x4.f.f(obj2) : x4.f.f92465b, obj, cVar);
        } catch (EvaluationAbortException unused) {
        }
        return cVar;
    }

    public String toString() {
        return this.f74406a.toString();
    }
}
