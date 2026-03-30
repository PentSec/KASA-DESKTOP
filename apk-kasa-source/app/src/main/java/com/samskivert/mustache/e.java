package com.samskivert.mustache;

import com.samskivert.mustache.MustacheException;
import com.samskivert.mustache.d;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import w6.FunctionExpression;

/* JADX INFO: compiled from: Template.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f10341e = new String("<no fetcher found>");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static d.v f10342f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final f[] f10343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d.f f10344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Map<C0190e, d.v> f10345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final w6.b f10346d;

    /* JADX INFO: compiled from: Template.java */
    class a extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f10347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f[] f10348c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar, f[] fVarArr) {
            super();
            this.f10347b = cVar;
            this.f10348c = fVarArr;
        }
    }

    /* JADX INFO: compiled from: Template.java */
    class b implements d.v {
        b() {
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            return e.f10341e;
        }
    }

    /* JADX INFO: compiled from: Template.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f10351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f10354e;

        public c(Object obj, c cVar, int i11, boolean z11, boolean z12) {
            this.f10350a = obj;
            this.f10351b = cVar;
            this.f10352c = i11;
            this.f10353d = z11;
            this.f10354e = z12;
        }

        public c a(Object obj) {
            return new c(obj, this, this.f10352c, this.f10353d, this.f10354e);
        }

        public c b(Object obj, int i11, boolean z11, boolean z12) {
            return new c(obj, this, i11, z11, z12);
        }
    }

    /* JADX INFO: compiled from: Template.java */
    public abstract class d {
        public d() {
        }
    }

    /* JADX INFO: renamed from: com.samskivert.mustache.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Template.java */
    protected static class C0190e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f10356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f10357b;

        public C0190e(Class<?> cls, String str) {
            this.f10356a = cls;
            this.f10357b = str;
        }

        public boolean equals(Object obj) {
            C0190e c0190e = (C0190e) obj;
            return c0190e.f10356a == this.f10356a && c0190e.f10357b.equals(this.f10357b);
        }

        public int hashCode() {
            return (this.f10356a.hashCode() * 31) + this.f10357b.hashCode();
        }

        public String toString() {
            return this.f10356a.getName() + SSLClient.COLON + this.f10357b;
        }
    }

    /* JADX INFO: compiled from: Template.java */
    protected static abstract class f {
        protected f() {
        }

        protected static void b(Writer writer, String str) {
            try {
                writer.write(str);
            } catch (IOException e11) {
                throw new MustacheException(e11);
            }
        }

        abstract void a(e eVar, c cVar, Writer writer);
    }

    protected e(f[] fVarArr, d.f fVar, w6.b bVar) {
        this.f10343a = fVarArr;
        this.f10344b = fVar;
        this.f10345c = fVar.f10315j.b();
        this.f10346d = bVar;
    }

    protected static boolean l(String str) {
        return ".".equals(str) || "this".equals(str);
    }

    protected Object a(String str, int i11, boolean z11, Object obj) {
        if (obj != f10341e) {
            return obj;
        }
        if (z11) {
            return null;
        }
        throw new MustacheException.Context("No method or field with name '" + str + "' on line " + i11, str, i11);
    }

    protected d b(f[] fVarArr, c cVar) {
        return new a(cVar, fVarArr);
    }

    public String c(Object obj) throws MustacheException {
        StringWriter stringWriter = new StringWriter();
        d(obj, stringWriter);
        return stringWriter.toString();
    }

    public void d(Object obj, Writer writer) throws MustacheException {
        e(new c(obj, null, 0, false, false), writer);
    }

    protected void e(c cVar, Writer writer) throws MustacheException {
        for (f fVar : this.f10343a) {
            fVar.a(this, cVar, writer);
        }
    }

    protected Object f(c cVar, String str, int i11, boolean z11) {
        String[] strArrSplit = str.split("\\.");
        Object objI = i(cVar, strArrSplit[0], i11, z11);
        for (int i12 = 1; i12 < strArrSplit.length; i12++) {
            if (objI == f10341e) {
                if (z11) {
                    return null;
                }
                throw new MustacheException.Context("Missing context for compound variable '" + str + "' on line " + i11 + ". '" + strArrSplit[i12 - 1] + "' was not found.", str, i11);
            }
            if (objI == null) {
                return null;
            }
            objI = j(objI, strArrSplit[i12], i11);
        }
        return a(str, i11, z11, objI);
    }

    protected Object g(c cVar, FunctionExpression functionExpression, int i11) {
        Object objI = i(cVar, functionExpression.getFunctionName(), i11, true);
        if (!(objI instanceof d.k)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : functionExpression.b()) {
                if (obj instanceof FunctionExpression) {
                    Object objG = g(cVar, (FunctionExpression) obj, i11);
                    if (objG != null) {
                        arrayList.add(objG);
                    }
                } else if (obj instanceof String) {
                    Object objI2 = i(cVar, (String) obj, i11, true);
                    if (objI2 == null) {
                        arrayList.add(obj);
                    } else {
                        arrayList.add(objI2);
                    }
                }
            }
            return ((d.k) objI).a(cVar.f10350a, arrayList);
        } catch (Exception e11) {
            throw new MustacheException(e11);
        }
    }

    protected Object h(c cVar, String str, int i11) {
        Object objI = i(cVar, str, i11, !this.f10344b.f10307b);
        return objI == null ? Collections.emptyList() : objI;
    }

    protected Object i(c cVar, String str, int i11, boolean z11) {
        if (str.equals("@first")) {
            return Boolean.valueOf(cVar.f10353d);
        }
        if (str.equals("@last")) {
            return Boolean.valueOf(cVar.f10354e);
        }
        if (str.equals("@index")) {
            return Integer.valueOf(cVar.f10352c);
        }
        if (str.equals("@indexPlusOne")) {
            return Integer.valueOf(cVar.f10352c + 1);
        }
        if (this.f10344b.f10306a) {
            return a(str, i11, z11, j(cVar.f10350a, str, i11));
        }
        if (this.f10346d.b(str) && !this.f10346d.a(str)) {
            FunctionExpression functionExpressionC = this.f10346d.c(str);
            if (functionExpressionC != null) {
                return g(cVar, functionExpressionC, i11);
            }
            throw new MustacheException.Context("Could not parse function", str, i11);
        }
        for (c cVar2 = cVar; cVar2 != null; cVar2 = cVar2.f10351b) {
            Object objJ = j(cVar2.f10350a, str, i11);
            if (objJ != f10341e) {
                return objJ;
            }
        }
        if (!str.equals(".") && str.indexOf(".") != -1) {
            return f(cVar, str, i11, z11);
        }
        if (!this.f10346d.b(str)) {
            return a(str, i11, z11, f10341e);
        }
        FunctionExpression functionExpressionC2 = this.f10346d.c(str);
        if (functionExpressionC2 != null) {
            return g(cVar, functionExpressionC2, i11);
        }
        throw new MustacheException.Context("Could not parse function", str, i11);
    }

    protected Object j(Object obj, String str, int i11) {
        d.v vVarC;
        if (l(str)) {
            return obj;
        }
        if (obj == null) {
            throw new NullPointerException("Null context for variable '" + str + "' on line " + i11);
        }
        C0190e c0190e = new C0190e(obj.getClass(), str);
        d.v vVar = this.f10345c.get(c0190e);
        if (vVar != null) {
            try {
                return vVar.a(obj, str);
            } catch (Exception unused) {
                vVarC = this.f10344b.f10315j.c(obj, c0190e.f10357b);
            }
        } else {
            vVarC = this.f10344b.f10315j.c(obj, c0190e.f10357b);
        }
        if (vVarC == null) {
            vVarC = f10342f;
        }
        try {
            Object objA = vVarC.a(obj, str);
            this.f10345c.put(c0190e, vVarC);
            return objA;
        } catch (Exception e11) {
            throw new MustacheException.Context("Failure fetching variable '" + str + "' on line " + i11, str, i11, e11);
        }
    }

    protected Object k(c cVar, String str, int i11) {
        Object objI = i(cVar, str, i11, this.f10344b.f10309d);
        return objI == null ? this.f10344b.c(str) : objI;
    }
}
