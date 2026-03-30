package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.InvalidPathException;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: PredicatePathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Collection<w4.e> f9648e;

    e(w4.e eVar) {
        this.f9648e = Arrays.asList(eVar);
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (cVar.e().g(obj)) {
            if (n(obj, cVar.g(), cVar.configuration(), cVar)) {
                if (!cVar.d()) {
                    fVar = x4.f.f92465b;
                }
                if (g()) {
                    cVar.b(str, fVar, obj);
                    return;
                } else {
                    l().b(str, fVar, obj, cVar);
                    return;
                }
            }
            return;
        }
        int i11 = 0;
        if (!cVar.e().j(obj)) {
            if (k()) {
                throw new InvalidPathException(String.format("Filter: %s can not be applied to primitives. Current context is: %s", toString(), obj));
            }
            return;
        }
        Iterator<?> it = cVar.e().f(obj).iterator();
        while (it.hasNext()) {
            if (n(it.next(), cVar.g(), cVar.configuration(), cVar)) {
                d(i11, str, obj, cVar);
            }
            i11++;
        }
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (int i11 = 0; i11 < this.f9648e.size(); i11++) {
            if (i11 != 0) {
                sb2.append(SSLClient.COMMA);
            }
            sb2.append("?");
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        return false;
    }

    public boolean n(Object obj, Object obj2, w4.a aVar, d5.c cVar) {
        d5.f fVar = new d5.f(obj, obj2, aVar, cVar.c());
        Iterator<w4.e> it = this.f9648e.iterator();
        while (it.hasNext()) {
            if (!it.next().a(fVar)) {
                return false;
            }
        }
        return true;
    }

    e(Collection<w4.e> collection) {
        this.f9648e = collection;
    }
}
