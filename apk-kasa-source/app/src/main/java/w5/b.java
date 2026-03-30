package w5;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: IdHashMap.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends c {
    public b(e eVar) {
        super(new HashMap(), eVar);
    }

    @Override // w5.c
    protected a c(Object obj) {
        return new g(obj, this.f92000b);
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return super.get(obj);
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // w5.c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object obj) {
        return super.remove(obj);
    }
}
