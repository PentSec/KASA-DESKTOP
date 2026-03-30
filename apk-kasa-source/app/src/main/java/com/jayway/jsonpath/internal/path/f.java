package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.InvalidPathException;
import com.jayway.jsonpath.PathNotFoundException;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PropertyPathToken.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f9649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9650f;

    public f(List<String> list, char c11) {
        if (list.isEmpty()) {
            throw new InvalidPathException("Empty properties");
        }
        this.f9649e = list;
        this.f9650f = Character.toString(c11);
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        if (!cVar.e().g(obj)) {
            if (k()) {
                throw new PathNotFoundException(String.format("Expected to find an object with property %s in path %s but found '%s'. This is not a json object according to the JsonProvider: '%s'.", c(), str, obj == null ? "null" : obj.getClass().getName(), cVar.configuration().h().getClass().getName()));
            }
        } else {
            if (p() || o()) {
                e(str, obj, cVar, this.f9649e);
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(null);
            Iterator<String> it = this.f9649e.iterator();
            while (it.hasNext()) {
                arrayList.set(0, it.next());
                e(str, obj, cVar, arrayList);
            }
        }
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        return "[" + x4.g.e(SSLClient.COMMA, this.f9650f, this.f9649e) + "]";
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        return p() || o();
    }

    public List<String> n() {
        return this.f9649e;
    }

    public boolean o() {
        return g() && this.f9649e.size() > 1;
    }

    public boolean p() {
        return this.f9649e.size() == 1;
    }
}
