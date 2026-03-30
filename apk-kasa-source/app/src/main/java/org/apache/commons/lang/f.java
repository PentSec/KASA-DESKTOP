package org.apache.commons.lang;

import java.io.PrintStream;

/* JADX INFO: compiled from: SystemUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class f {
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final float R;
    public static final int S;
    public static final boolean T;
    public static final boolean U;
    public static final boolean V;
    public static final boolean W;
    public static final boolean X;
    public static final boolean Y;
    public static final boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final boolean f84627a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final boolean f84629b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final boolean f84631c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final boolean f84633d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final boolean f84635e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final boolean f84637f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final boolean f84639g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final boolean f84641h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final boolean f84643i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final boolean f84645j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f84647k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final boolean f84649l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final boolean f84651m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final boolean f84653n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final boolean f84655o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final boolean f84657p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final boolean f84659q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final boolean f84661r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final boolean f84663s0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f84626a = g("awt.toolkit");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f84628b = g("file.encoding");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f84630c = g("file.separator");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f84632d = g("java.awt.fonts");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f84634e = g("java.awt.graphicsenv");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f84636f = g("java.awt.headless");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f84638g = g("java.awt.printerjob");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f84640h = g("java.class.path");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f84642i = g("java.class.version");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f84644j = g("java.compiler");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f84646k = g("java.endorsed.dirs");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f84648l = g("java.ext.dirs");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f84650m = g("java.home");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f84652n = g("java.io.tmpdir");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f84654o = g("java.library.path");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f84656p = g("java.runtime.name");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f84658q = g("java.runtime.version");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f84660r = g("java.specification.name");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f84662s = g("java.specification.vendor");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f84664t = g("java.specification.version");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f84665u = g("java.util.prefs.PreferencesFactory");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f84666v = g("java.vendor");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f84667w = g("java.vendor.url");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f84668x = g("java.version");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f84669y = g("java.vm.info");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f84670z = g("java.vm.name");
    public static final String A = g("java.vm.specification.name");
    public static final String B = g("java.vm.specification.vendor");
    public static final String C = g("java.vm.specification.version");
    public static final String D = g("java.vm.vendor");
    public static final String E = g("java.vm.version");
    public static final String F = g("line.separator");
    public static final String G = g("os.arch");
    public static final String H = g("os.name");
    public static final String I = g("os.version");
    public static final String J = g("path.separator");

    static {
        K = g(g("user.country") == null ? "user.region" : "user.country");
        L = g("user.dir");
        M = g("user.home");
        N = g("user.language");
        O = g("user.name");
        P = g("user.timezone");
        Q = d();
        R = a();
        S = b();
        T = c("1.1");
        U = c("1.2");
        V = c("1.3");
        W = c("1.4");
        X = c("1.5");
        Y = c("1.6");
        Z = c("1.7");
        boolean zF = f("AIX");
        f84627a0 = zF;
        boolean zF2 = f("HP-UX");
        f84629b0 = zF2;
        boolean zF3 = f("Irix");
        f84631c0 = zF3;
        boolean z11 = f("Linux") || f("LINUX");
        f84633d0 = z11;
        f84635e0 = f("Mac");
        boolean zF4 = f("Mac OS X");
        f84637f0 = zF4;
        f84639g0 = f("OS/2");
        boolean zF5 = f("Solaris");
        f84641h0 = zF5;
        boolean zF6 = f("SunOS");
        f84643i0 = zF6;
        f84645j0 = zF || zF2 || zF3 || z11 || zF4 || zF5 || zF6;
        f84647k0 = f("Windows");
        f84649l0 = e("Windows", "5.0");
        f84651m0 = e("Windows 9", "4.0");
        f84653n0 = e("Windows 9", "4.1");
        f84655o0 = e("Windows", "4.9");
        f84657p0 = f("Windows NT");
        f84659q0 = e("Windows", "5.1");
        f84661r0 = e("Windows", "6.0");
        f84663s0 = e("Windows", "6.1");
    }

    private static float a() {
        return m(l(f84668x, 3));
    }

    private static int b() {
        return n(l(f84668x, 3));
    }

    private static boolean c(String str) {
        return i(Q, str);
    }

    private static String d() {
        if (f84668x == null) {
            return null;
        }
        int i11 = 0;
        while (true) {
            String str = f84668x;
            if (i11 >= str.length()) {
                return null;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                return str.substring(i11);
            }
            i11++;
        }
    }

    private static boolean e(String str, String str2) {
        return j(H, I, str, str2);
    }

    private static boolean f(String str) {
        return k(H, str);
    }

    private static String g(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Caught a SecurityException reading the system property '");
            stringBuffer.append(str);
            stringBuffer.append("'; the SystemUtils property value will default to null.");
            printStream.println(stringBuffer.toString());
            return null;
        }
    }

    public static boolean h(float f11) {
        return R >= f11;
    }

    static boolean i(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.startsWith(str2);
    }

    static boolean j(String str, String str2, String str3, String str4) {
        return str != null && str2 != null && str.startsWith(str3) && str2.startsWith(str4);
    }

    static boolean k(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.startsWith(str2);
    }

    private static int[] l(String str, int i11) {
        if (str == null) {
            return a.f84584f;
        }
        String[] strArrJ = e.j(str, "._- ");
        int iMin = Math.min(i11, strArrJ.length);
        int[] iArr = new int[iMin];
        int i12 = 0;
        for (int i13 = 0; i13 < strArrJ.length && i12 < i11; i13++) {
            String str2 = strArrJ[i13];
            if (str2.length() > 0) {
                try {
                    iArr[i12] = Integer.parseInt(str2);
                    i12++;
                } catch (Exception unused) {
                }
            }
        }
        if (iMin <= i12) {
            return iArr;
        }
        int[] iArr2 = new int[i12];
        System.arraycopy(iArr, 0, iArr2, 0, i12);
        return iArr2;
    }

    private static float m(int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                return iArr[0];
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(iArr[0]);
            stringBuffer.append('.');
            for (int i11 = 1; i11 < iArr.length; i11++) {
                stringBuffer.append(iArr[i11]);
            }
            try {
                return Float.parseFloat(stringBuffer.toString());
            } catch (Exception unused) {
            }
        }
        return 0.0f;
    }

    private static int n(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i11 = length >= 1 ? iArr[0] * 100 : 0;
        if (length >= 2) {
            i11 += iArr[1] * 10;
        }
        return length >= 3 ? i11 + iArr[2] : i11;
    }
}
