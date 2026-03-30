package g80;

/* JADX INFO: compiled from: ValueUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class x {
    public static <T> boolean a(T t11, T t12) {
        if (t11 == null && t12 == null) {
            return true;
        }
        if (t11 == null || t12 == null) {
            return false;
        }
        return t11.equals(t12);
    }

    public static <T> T b(T t11, T t12) {
        return t11 == null ? t12 : t11;
    }
}
