package d5;

import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import w4.e;

/* JADX INFO: compiled from: PredicateContextImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements e.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f74425e = LoggerFactory.getLogger((Class<?>) f.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f74426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f74427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w4.a f74428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<x4.e, Object> f74429d;

    public f(Object obj, Object obj2, w4.a aVar, HashMap<x4.e, Object> map) {
        this.f74426a = obj;
        this.f74427b = obj2;
        this.f74428c = aVar;
        this.f74429d = map;
    }

    @Override // w4.e.a
    public Object a() {
        return this.f74426a;
    }

    @Override // w4.e.a
    public Object b() {
        return this.f74427b;
    }

    public Object c(x4.e eVar) {
        if (!eVar.b()) {
            return eVar.d(this.f74426a, this.f74427b, this.f74428c).getValue();
        }
        if (!this.f74429d.containsKey(eVar)) {
            Object obj = this.f74427b;
            Object value = eVar.d(obj, obj, this.f74428c).getValue();
            this.f74429d.put(eVar, value);
            return value;
        }
        f74425e.debug("Using cached result for root path: " + eVar.toString());
        return this.f74429d.get(eVar);
    }

    @Override // w4.e.a
    public w4.a configuration() {
        return this.f74428c;
    }
}
