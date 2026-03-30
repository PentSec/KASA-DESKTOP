package xm;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;

/* JADX INFO: compiled from: TraceCaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f92854a = "a";

    @Nullable
    public static String a() {
        String name = null;
        try {
            Class<?> clsA = new ym.a().a();
            if (clsA != null) {
                name = b(clsA).getName();
            }
        } catch (Exception e11) {
            r.g(f92854a, r.d(e11));
        }
        r.f(f92854a, "getCallingClassName : " + name);
        return name;
    }

    private static Class<?> b(@NonNull Class<?> cls) {
        Class<?> enclosingClass = cls.getEnclosingClass();
        return enclosingClass != null ? enclosingClass : cls;
    }
}
