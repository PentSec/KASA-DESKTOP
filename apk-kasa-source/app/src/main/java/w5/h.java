package w5;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: WeakIdHashKey.java */
/* JADX INFO: loaded from: classes2.dex */
final class h extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f92014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f92015c;

    /* JADX INFO: compiled from: WeakIdHashKey.java */
    class a extends WeakReference {
        public a(Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
        }

        h a() {
            return h.this;
        }
    }

    public h(Object obj, e eVar, ReferenceQueue referenceQueue) {
        super(eVar);
        if (obj == null) {
            throw new UnsupportedOperationException("Collection does not accept nulls!");
        }
        this.f92014b = new a(obj, referenceQueue);
        this.f92015c = eVar.a(obj);
    }

    @Override // w5.a
    public Object a() {
        return this.f92014b.get();
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            a aVar = this.f92014b;
            if (aVar == hVar.f92014b) {
                return true;
            }
            Object obj2 = aVar.get();
            Object obj3 = hVar.f92014b.get();
            if (obj2 != null && obj3 != null) {
                return this.f91998a.b(obj2, obj3);
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f92015c;
    }
}
