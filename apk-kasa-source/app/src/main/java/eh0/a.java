package eh0;

import org.apache.commons.lang.e;

/* JADX INFO: compiled from: NumberUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Long f75192a = new Long(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Long f75193b = new Long(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Long f75194c = new Long(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Integer f75195d = new Integer(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Integer f75196e = new Integer(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f75197f = new Integer(-1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Short f75198g = new Short((short) 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Short f75199h = new Short((short) 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Short f75200i = new Short((short) -1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Byte f75201j = new Byte((byte) 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Byte f75202k = new Byte((byte) 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Byte f75203l = new Byte((byte) -1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Double f75204m = new Double(0.0d);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Double f75205n = new Double(1.0d);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Double f75206o = new Double(-1.0d);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Float f75207p = new Float(0.0f);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Float f75208q = new Float(1.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Float f75209r = new Float(-1.0f);

    public static int a(double d11, double d12) {
        if (d11 < d12) {
            return -1;
        }
        if (d11 > d12) {
            return 1;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(d11);
        long jDoubleToLongBits2 = Double.doubleToLongBits(d12);
        if (jDoubleToLongBits == jDoubleToLongBits2) {
            return 0;
        }
        return jDoubleToLongBits < jDoubleToLongBits2 ? -1 : 1;
    }

    public static int b(float f11, float f12) {
        if (f11 < f12) {
            return -1;
        }
        if (f11 > f12) {
            return 1;
        }
        int iFloatToIntBits = Float.floatToIntBits(f11);
        int iFloatToIntBits2 = Float.floatToIntBits(f12);
        if (iFloatToIntBits == iFloatToIntBits2) {
            return 0;
        }
        return iFloatToIntBits < iFloatToIntBits2 ? -1 : 1;
    }

    public static boolean c(String str) {
        if (e.d(str)) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (!Character.isDigit(str.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0067, code lost:
    
        if (r3 >= r0.length) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0069, code lost:
    
        r0 = r0[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006b, code lost:
    
        if (r0 < '0') goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006d, code lost:
    
        if (r0 > '9') goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x006f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0070, code lost:
    
        if (r0 == 'e') goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0072, code lost:
    
        if (r0 != 'E') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0075, code lost:
    
        if (r0 != '.') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0077, code lost:
    
        if (r13 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0079, code lost:
    
        if (r12 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007c, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x007d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x007e, code lost:
    
        if (r6 != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0082, code lost:
    
        if (r0 == 'd') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0086, code lost:
    
        if (r0 == 'D') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0088, code lost:
    
        if (r0 == 'f') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x008c, code lost:
    
        if (r0 != 'F') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008e, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0091, code lost:
    
        if (r0 == 'l') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
    
        if (r0 != 'L') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0098, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0099, code lost:
    
        if (r11 == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x009b, code lost:
    
        if (r12 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x009e, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x009f, code lost:
    
        if (r6 != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00a1, code lost:
    
        if (r11 == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00a4, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00bb, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eh0.a.d(java.lang.String):boolean");
    }
}
