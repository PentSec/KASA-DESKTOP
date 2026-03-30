package h6;

import i6.g;

/* JADX INFO: compiled from: VersionUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f77048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f77049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f77050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f77051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Integer f77052e;

    static {
        Integer num;
        String property;
        g gVarE = i6.d.e(e.class);
        f77048a = gVarE;
        int[] iArrA = {1, 1};
        f77049b = iArrA;
        String property2 = System.getProperty("java.version");
        if (property2 != null) {
            try {
                iArrA = a(property2);
            } catch (NumberFormatException unused) {
                if (f77048a.f(i6.c.f77867l)) {
                    f77048a.a("java.version ''" + property2 + "'' could not be parsed. Defaulting to JDK 1.1.");
                }
                iArrA = f77049b;
            }
        } else if (gVarE.f(i6.c.f77867l)) {
            gVarE.a("Could not find java.version System property. Defaulting to JDK 1.1");
        }
        int i11 = iArrA.length > 0 ? 0 + (iArrA[0] * 10) : 0;
        if (iArrA.length > 1) {
            i11 += iArrA[1];
        }
        f77050c = iArrA;
        f77051d = i11;
        try {
            property = System.getProperty("sun.arch.data.model");
        } catch (Exception unused2) {
        }
        if (property != null) {
            num = new Integer(property);
            if (num != null || num.intValue() == 32 || num.intValue() == 64) {
                f77052e = num;
            }
            g gVar = f77048a;
            if (gVar.f(i6.c.f77867l)) {
                gVar.a("Determined a surprising jvmNumerOfBits: " + num + ". Setting jvmNumberOfBits to unknown (null).");
            }
            f77052e = null;
            return;
        }
        num = null;
        if (num != null) {
        }
        f77052e = num;
    }

    public static int[] a(String str) throws NumberFormatException {
        return b(str, str.split("\\D+"));
    }

    private static int[] b(String str, String[] strArr) throws NumberFormatException {
        int length = strArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            try {
                iArr[i11] = Integer.parseInt(strArr[i11]);
            } catch (NumberFormatException e11) {
                if (i11 <= 1) {
                    throw e11;
                }
                g gVar = f77048a;
                i6.c cVar = i6.c.f77864i;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "JVM version string (" + str + ") contains non-integral component (" + strArr[i11] + "). Using precending components only to resolve JVM version.");
                }
                int[] iArr2 = new int[i11];
                System.arraycopy(iArr, 0, iArr2, 0, i11);
                return iArr2;
            }
        }
        return iArr;
    }

    public static boolean c() {
        return f77051d >= 14;
    }
}
