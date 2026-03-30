package h6;

/* JADX INFO: compiled from: ObjectUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static int b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
