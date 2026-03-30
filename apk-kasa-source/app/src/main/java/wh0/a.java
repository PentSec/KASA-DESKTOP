package wh0;

import ci0.c;
import ci0.d;
import java.util.Hashtable;
import ji0.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Hashtable f92121a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Hashtable f92122b = new Hashtable();

    static {
        a("B-571", d.F);
        a("B-409", d.D);
        a("B-283", d.f2023n);
        a("B-233", d.f2029t);
        a("B-163", d.f2021l);
        a("K-571", d.E);
        a("K-409", d.C);
        a("K-283", d.f2022m);
        a("K-233", d.f2028s);
        a("K-163", d.f2011b);
        a("P-521", d.B);
        a("P-384", d.A);
        a("P-256", d.H);
        a("P-224", d.f2035z);
        a("P-192", d.G);
    }

    static void a(String str, m mVar) {
        f92121a.put(str, mVar);
        f92122b.put(mVar, str);
    }

    public static j b(String str) {
        m mVar = (m) f92121a.get(i.j(str));
        if (mVar != null) {
            return c(mVar);
        }
        return null;
    }

    public static j c(m mVar) {
        return c.i(mVar);
    }

    public static String d(m mVar) {
        return (String) f92122b.get(mVar);
    }

    public static m e(String str) {
        return (m) f92121a.get(i.j(str));
    }
}
