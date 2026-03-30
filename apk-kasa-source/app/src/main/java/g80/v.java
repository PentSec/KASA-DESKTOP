package g80;

import java.util.Collection;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes6.dex */
public class v {
    public static int a(Integer num, int i11) {
        return num == null ? i11 : num.intValue();
    }

    public static boolean b(Boolean bool, boolean z11) {
        return bool == null ? z11 : bool.booleanValue();
    }

    public static boolean c(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean d(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    public static boolean e(String str) {
        return !c(str);
    }
}
