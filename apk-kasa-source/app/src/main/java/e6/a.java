package e6;

import java.util.Map;

/* JADX INFO: compiled from: AbstractStrongCoalescer.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map f74962a;

    a(Map map) {
        this.f74962a = map;
    }

    @Override // e6.e
    public Object a(Object obj) {
        Object obj2 = this.f74962a.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        this.f74962a.put(obj, obj);
        return obj;
    }
}
