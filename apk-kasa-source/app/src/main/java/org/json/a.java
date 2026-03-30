package org.json;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: JSONArray.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f85799a;

    public a() {
        this.f85799a = new ArrayList();
    }

    public Object a(int i11) throws JSONException {
        Object objH = h(i11);
        if (objH != null) {
            return objH;
        }
        throw new JSONException("JSONArray[" + i11 + "] not found.");
    }

    public int b(int i11) throws JSONException {
        Object objA = a(i11);
        try {
            return objA instanceof Number ? ((Number) objA).intValue() : Integer.parseInt((String) objA);
        } catch (Exception unused) {
            throw new JSONException("JSONArray[" + i11 + "] is not a number.");
        }
    }

    public b c(int i11) throws JSONException {
        Object objA = a(i11);
        if (objA instanceof b) {
            return (b) objA;
        }
        throw new JSONException("JSONArray[" + i11 + "] is not a JSONObject.");
    }

    public long d(int i11) throws JSONException {
        Object objA = a(i11);
        try {
            return objA instanceof Number ? ((Number) objA).longValue() : Long.parseLong((String) objA);
        } catch (Exception unused) {
            throw new JSONException("JSONArray[" + i11 + "] is not a number.");
        }
    }

    public String e(int i11) throws JSONException {
        Object objA = a(i11);
        if (objA instanceof String) {
            return (String) objA;
        }
        throw new JSONException("JSONArray[" + i11 + "] not a string.");
    }

    public String f(String str) throws JSONException {
        int iG = g();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < iG; i11++) {
            if (i11 > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(b.valueToString(this.f85799a.get(i11)));
        }
        return stringBuffer.toString();
    }

    public int g() {
        return this.f85799a.size();
    }

    public Object h(int i11) {
        if (i11 < 0 || i11 >= g()) {
            return null;
        }
        return this.f85799a.get(i11);
    }

    public int i(int i11) {
        return j(i11, 0);
    }

    public int j(int i11, int i12) {
        try {
            return b(i11);
        } catch (Exception unused) {
            return i12;
        }
    }

    public b k(int i11) {
        Object objH = h(i11);
        if (objH instanceof b) {
            return (b) objH;
        }
        return null;
    }

    public long l(int i11) {
        return m(i11, 0L);
    }

    public long m(int i11, long j11) {
        try {
            return d(i11);
        } catch (Exception unused) {
            return j11;
        }
    }

    public String n(int i11) {
        return o(i11, "");
    }

    public String o(int i11, String str) {
        Object objH = h(i11);
        return objH != null ? objH.toString() : str;
    }

    public a p(int i11) {
        r(new Integer(i11));
        return this;
    }

    public a q(int i11, Object obj) throws JSONException {
        b.testValidity(obj);
        if (i11 < 0) {
            throw new JSONException("JSONArray[" + i11 + "] not found.");
        }
        if (i11 < g()) {
            this.f85799a.set(i11, obj);
        } else {
            while (i11 != g()) {
                r(b.NULL);
            }
            r(obj);
        }
        return this;
    }

    public a r(Object obj) {
        this.f85799a.add(obj);
        return this;
    }

    public String s(int i11) throws JSONException {
        return t(i11, 0);
    }

    String t(int i11, int i12) throws JSONException {
        int iG = g();
        if (iG == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        if (iG == 1) {
            stringBuffer.append(b.valueToString(this.f85799a.get(0), i11, i12));
        } else {
            int i13 = i12 + i11;
            stringBuffer.append('\n');
            for (int i14 = 0; i14 < iG; i14++) {
                if (i14 > 0) {
                    stringBuffer.append(",\n");
                }
                for (int i15 = 0; i15 < i13; i15++) {
                    stringBuffer.append(' ');
                }
                stringBuffer.append(b.valueToString(this.f85799a.get(i14), i11, i13));
            }
            stringBuffer.append('\n');
            for (int i16 = 0; i16 < i12; i16++) {
                stringBuffer.append(' ');
            }
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    public String toString() {
        try {
            return '[' + f(SSLClient.COMMA) + ']';
        } catch (Exception unused) {
            return null;
        }
    }

    public Writer u(Writer writer) throws JSONException {
        try {
            int iG = g();
            writer.write(91);
            int i11 = 0;
            boolean z11 = false;
            while (i11 < iG) {
                if (z11) {
                    writer.write(44);
                }
                Object obj = this.f85799a.get(i11);
                if (obj instanceof b) {
                    ((b) obj).write(writer);
                } else if (obj instanceof a) {
                    ((a) obj).u(writer);
                } else {
                    writer.write(b.valueToString(obj));
                }
                i11++;
                z11 = true;
            }
            writer.write(93);
            return writer;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public a(d dVar) throws JSONException {
        this();
        if (dVar.f() == '[') {
            if (dVar.f() == ']') {
                return;
            }
            dVar.a();
            while (true) {
                if (dVar.f() == ',') {
                    dVar.a();
                    this.f85799a.add(b.NULL);
                } else {
                    dVar.a();
                    this.f85799a.add(dVar.h());
                }
                char cF = dVar.f();
                if (cF != ',' && cF != ';') {
                    if (cF != ']') {
                        throw dVar.i("Expected a ',' or ']'");
                    }
                    return;
                } else if (dVar.f() == ']') {
                    return;
                } else {
                    dVar.a();
                }
            }
        } else {
            throw dVar.i("A JSONArray text must start with '['");
        }
    }

    public a(String str) throws JSONException {
        this(new d(str));
    }

    public a(Collection collection) {
        this.f85799a = new ArrayList();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f85799a.add(b.wrap(it.next()));
            }
        }
    }

    public a(Object obj) throws JSONException {
        this();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                r(b.wrap(Array.get(obj, i11)));
            }
            return;
        }
        throw new JSONException("JSONArray initial value should be a string or collection or array.");
    }
}
