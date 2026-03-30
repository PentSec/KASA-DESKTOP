package v5;

import com.mchange.v1.cachedstore.CachedStoreException;
import java.util.HashMap;
import java.util.Map;
import v5.a;

/* JADX INFO: compiled from: NoCleanupCachedStore.java */
/* JADX INFO: loaded from: classes2.dex */
class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map f91224a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a.InterfaceC0763a f91225b;

    public d(a.InterfaceC0763a interfaceC0763a) {
        this.f91225b = interfaceC0763a;
    }

    @Override // v5.a
    public Object a(Object obj) throws CachedStoreException {
        try {
            Object objB = b(obj);
            if ((objB == null || this.f91225b.b(obj, objB)) && (objB = this.f91225b.a(obj)) != null) {
                c(obj, objB);
            }
            return objB;
        } catch (CachedStoreException e11) {
            throw e11;
        } catch (Exception e12) {
            e12.printStackTrace();
            throw new CachedStoreException(e12);
        }
    }

    public Object b(Object obj) {
        return this.f91224a.get(obj);
    }

    public void c(Object obj, Object obj2) throws CachedStoreException {
        this.f91224a.put(obj, obj2);
    }
}
