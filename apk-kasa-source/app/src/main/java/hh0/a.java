package hh0;

/* JADX INFO: compiled from: NumberUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Long f77250a = 0L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Long f77251b = 1L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Long f77252c = -1L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Integer f77253d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Integer f77254e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f77255f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer f77256g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Short f77257h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Short f77258i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Short f77259j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Byte f77260k = (byte) 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Byte f77261l = (byte) 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Byte f77262m = (byte) -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Double f77263n = Double.valueOf(0.0d);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Double f77264o = Double.valueOf(1.0d);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Double f77265p = Double.valueOf(-1.0d);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Float f77266q = Float.valueOf(0.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Float f77267r = Float.valueOf(1.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Float f77268s = Float.valueOf(-1.0f);

    public static int a(byte b11, byte b12) {
        return b11 - b12;
    }

    public static int b(int i11, int i12) {
        if (i11 == i12) {
            return 0;
        }
        return i11 < i12 ? -1 : 1;
    }

    public static int c(long j11, long j12) {
        if (j11 == j12) {
            return 0;
        }
        return j11 < j12 ? -1 : 1;
    }

    public static int d(short s11, short s12) {
        if (s11 == s12) {
            return 0;
        }
        return s11 < s12 ? -1 : 1;
    }

    public static float e(String str, float f11) {
        if (str == null) {
            return f11;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f11;
        }
    }
}
