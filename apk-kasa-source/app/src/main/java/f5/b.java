package f5;

import com.google.gson.Gson;
import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.l;
import com.jayway.jsonpath.InvalidJsonException;
import com.jayway.jsonpath.JsonPathException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GsonJsonProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f75670c = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Gson f75671b;

    public b(Gson gson) {
        this.f75671b = gson;
    }

    private h m(Object obj) {
        return this.f75671b.A(obj);
    }

    private e n(Object obj) {
        return (e) obj;
    }

    private h o(Object obj) {
        return (h) obj;
    }

    private j p(Object obj) {
        return (j) obj;
    }

    private static Number q(Number number) {
        if (!(number instanceof LazilyParsedNumber)) {
            return number;
        }
        BigDecimal bigDecimal = new BigDecimal(((LazilyParsedNumber) number).toString());
        return bigDecimal.scale() <= 0 ? bigDecimal.compareTo(new BigDecimal(Integer.MAX_VALUE)) <= 0 ? Integer.valueOf(bigDecimal.intValue()) : Long.valueOf(bigDecimal.longValue()) : Double.valueOf(bigDecimal.doubleValue());
    }

    @Override // f5.a, f5.c
    public void a(Object obj, Object obj2, Object obj3) {
        if (g(obj)) {
            p(obj).o(obj2.toString(), m(obj3));
            return;
        }
        e eVarN = n(obj);
        int iIntValue = obj2 != null ? obj2 instanceof Integer ? ((Integer) obj2).intValue() : Integer.parseInt(obj2.toString()) : eVarN.size();
        if (iIntValue == eVarN.size()) {
            eVarN.o(m(obj3));
        } else {
            eVarN.t(iIntValue, m(obj3));
        }
    }

    @Override // f5.c
    public Object b() {
        return new e();
    }

    @Override // f5.a, f5.c
    public Collection<String> c(Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, h>> it = p(obj).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }

    @Override // f5.a, f5.c
    public void d(Object obj, int i11, Object obj2) {
        if (!j(obj)) {
            throw new UnsupportedOperationException();
        }
        e eVarN = n(obj);
        if (i11 == eVarN.size()) {
            eVarN.o(m(obj2));
        } else {
            eVarN.t(i11, m(obj2));
        }
    }

    @Override // f5.a, f5.c
    public Object e(Object obj, int i11) {
        return n(obj).s(i11);
    }

    @Override // f5.a, f5.c
    public Iterable<?> f(Object obj) {
        e eVarN = n(obj);
        ArrayList arrayList = new ArrayList(eVarN.size());
        Iterator<h> it = eVarN.iterator();
        while (it.hasNext()) {
            arrayList.add(i(it.next()));
        }
        return arrayList;
    }

    @Override // f5.a, f5.c
    public boolean g(Object obj) {
        return obj instanceof j;
    }

    @Override // f5.a, f5.c
    public Object h(Object obj, String str) {
        j jVarP = p(obj);
        return !jVarP.v(str) ? c.f75672a : i(jVarP.s(str));
    }

    @Override // f5.a, f5.c
    public Object i(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof h)) {
            return obj;
        }
        h hVar = (h) obj;
        if (hVar.l()) {
            return null;
        }
        if (!hVar.n()) {
            return obj;
        }
        l lVarG = hVar.g();
        return lVarG.s() ? lVarG.j() : lVarG.p() ? Boolean.valueOf(lVarG.a()) : lVarG.r() ? q(lVarG.i()) : obj;
    }

    @Override // f5.a, f5.c
    public boolean j(Object obj) {
        return (obj instanceof e) || (obj instanceof List);
    }

    @Override // f5.a, f5.c
    public int k(Object obj) {
        if (j(obj)) {
            return n(obj).size();
        }
        if (g(obj)) {
            return p(obj).entrySet().size();
        }
        if (obj instanceof h) {
            h hVarO = o(obj);
            if (hVarO.n()) {
                return hVarO.toString().length();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("length operation can not applied to ");
        sb2.append(obj);
        throw new JsonPathException(sb2.toString() != null ? obj.getClass().getName() : "null");
    }

    @Override // f5.c
    public Object l() {
        return new j();
    }

    @Override // f5.c
    public Object parse(String str) throws InvalidJsonException {
        return f75670c.a(str);
    }
}
