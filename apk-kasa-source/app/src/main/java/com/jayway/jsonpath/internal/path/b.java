package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.internal.function.ParamType;
import java.util.List;

/* JADX INFO: compiled from: FunctionPathToken.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<z4.a> f9642g;

    /* JADX INFO: compiled from: FunctionPathToken.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9643a;

        static {
            int[] iArr = new int[ParamType.values().length];
            f9643a = iArr;
            try {
                iArr[ParamType.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9643a[ParamType.JSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(String str, List<z4.a> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append((list == null || list.size() <= 0) ? "()" : "(...)");
        this.f9641f = sb2.toString();
        if (str != null) {
            this.f9640e = str;
            this.f9642g = list;
        } else {
            this.f9640e = null;
            this.f9642g = null;
        }
    }

    private void n(String str, x4.f fVar, Object obj, d5.c cVar) {
        List<z4.a> list = this.f9642g;
        if (list != null) {
            for (z4.a aVar : list) {
                if (!aVar.e()) {
                    int i11 = a.f9643a[aVar.d().ordinal()];
                    if (i11 == 1) {
                        aVar.f(aVar.c().d(cVar.g(), cVar.g(), cVar.configuration()).getValue());
                        aVar.g(Boolean.TRUE);
                    } else if (i11 == 2) {
                        aVar.f(cVar.configuration().h().parse(aVar.b()));
                        aVar.g(Boolean.TRUE);
                    }
                }
            }
        }
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public void b(String str, x4.f fVar, Object obj, d5.c cVar) {
        z4.b bVarA = z4.c.a(this.f9640e);
        n(str, fVar, obj, cVar);
        Object objA = bVarA.a(str, fVar, obj, cVar, this.f9642g);
        cVar.b(str + "." + this.f9640e, fVar, objA);
        if (g()) {
            return;
        }
        l().b(str, fVar, objA, cVar);
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public String c() {
        return "." + this.f9641f;
    }

    @Override // com.jayway.jsonpath.internal.path.c
    public boolean j() {
        return true;
    }
}
