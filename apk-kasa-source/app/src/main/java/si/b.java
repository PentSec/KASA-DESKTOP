package si;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: DataWrapperUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static <T> T a(a aVar) {
        if (aVar == 0) {
            return null;
        }
        return aVar.getClass().equals(d.class) ? (T) ((d) aVar).a() : aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static <T> a b(T t11) {
        if (t11.getClass().equals(String.class)) {
            return new d((String) t11);
        }
        if (t11 instanceof a) {
            return (a) t11;
        }
        return null;
    }
}
