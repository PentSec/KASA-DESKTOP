package xc0;

/* JADX INFO: compiled from: PanoramicUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static int a(float f11, int i11) {
        return ((int) Math.ceil(((double) (f11 - (i11 / 3.0f))) / 30.0d)) + 1;
    }

    public static String[] b(float f11, int i11, int i12) {
        float f12 = (f11 - (i11 / 3.0f)) / i12;
        return new String[]{String.valueOf(-f12), String.valueOf(f12)};
    }
}
