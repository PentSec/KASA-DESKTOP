package org.json;

import com.j256.ormlite.stmt.query.SimpleComparison;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: XML.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Character f85807a = new Character('&');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Character f85808b = new Character('\'');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Character f85809c = new Character('!');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Character f85810d = new Character('=');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Character f85811e = new Character('>');

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Character f85812f = new Character('<');

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Character f85813g = new Character('?');

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Character f85814h = new Character(StringUtil.DOUBLE_QUOTE);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Character f85815i = new Character('/');

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ef, code lost:
    
        r7 = r10.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f5, code lost:
    
        if ((r7 instanceof java.lang.String) == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0107, code lost:
    
        throw r10.i("Missing value");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(org.json.f r10, org.json.b r11, java.lang.String r12) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.e.a(org.json.f, org.json.b, java.lang.String):boolean");
    }

    public static Object b(String str) {
        if (str.equals("")) {
            return str;
        }
        if (str.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (str.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        if (str.equalsIgnoreCase("null")) {
            return b.NULL;
        }
        boolean z11 = false;
        if (str.equals("0")) {
            return new Integer(0);
        }
        try {
            char cCharAt = str.charAt(0);
            if (cCharAt == '-') {
                cCharAt = str.charAt(1);
                z11 = true;
            }
            if (cCharAt == '0') {
                if (str.charAt(z11 ? 2 : 1) == '0') {
                    return str;
                }
            }
            if (cCharAt >= '0' && cCharAt <= '9') {
                if (str.indexOf(46) >= 0) {
                    return Double.valueOf(str);
                }
                if (str.indexOf(101) < 0 && str.indexOf(69) < 0) {
                    Long l11 = new Long(str);
                    return l11.longValue() == ((long) l11.intValue()) ? new Integer(l11.intValue()) : l11;
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static b c(String str) throws JSONException {
        b bVar = new b();
        f fVar = new f(str);
        while (fVar.c() && fVar.o(SimpleComparison.LESS_THAN_OPERATION)) {
            a(fVar, bVar, null);
        }
        return bVar;
    }
}
