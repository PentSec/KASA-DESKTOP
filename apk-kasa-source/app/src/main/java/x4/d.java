package x4;

import java.util.Arrays;
import java.util.LinkedList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: JsonContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements w4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f92462c = LoggerFactory.getLogger((Class<?>) d.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w4.a f92463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f92464b;

    public d() {
        this(w4.a.d());
    }

    @Override // w4.f
    public <T> T a(String str, w4.e... eVarArr) {
        g.f(str, "path can not be null or empty", new Object[0]);
        e5.a aVarA = e5.b.a();
        String strTrim = str.trim();
        String strA = g.a(strTrim, new LinkedList(Arrays.asList(eVarArr)).toString());
        w4.d dVar = aVarA.get(strA);
        if (dVar != null) {
            return (T) c(dVar);
        }
        w4.d dVarA = w4.d.a(strTrim, eVarArr);
        aVarA.a(strA, dVarA);
        return (T) c(dVarA);
    }

    public w4.b b(String str) {
        g.f(str, "json string can not be null or empty", new Object[0]);
        this.f92464b = this.f92463a.h().parse(str);
        return this;
    }

    public <T> T c(w4.d dVar) {
        g.g(dVar, "path can not be null", new Object[0]);
        return (T) dVar.c(this.f92464b, this.f92463a);
    }

    public d(w4.a aVar) {
        g.g(aVar, "configuration can not be null", new Object[0]);
        this.f92463a = aVar;
    }
}
