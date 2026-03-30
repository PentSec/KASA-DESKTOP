package e6;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: AbstractWeakCoalescer.java */
/* JADX INFO: loaded from: classes3.dex */
class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map f74963a;

    b(Map map) {
        this.f74963a = map;
    }

    @Override // e6.e
    public Object a(Object obj) {
        WeakReference weakReference = (WeakReference) this.f74963a.get(obj);
        Object obj2 = weakReference != null ? weakReference.get() : null;
        if (obj2 != null) {
            return obj2;
        }
        this.f74963a.put(obj, new WeakReference(obj));
        return obj;
    }
}
