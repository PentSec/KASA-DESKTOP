package z70;

import android.content.Context;

/* JADX INFO: compiled from: DaoSessionUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f93643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.tplink.libtpmediaother.database.model.b f93644b;

    public static com.tplink.libtpmediaother.database.model.b a() {
        if (f93644b == null) {
            synchronized (d.class) {
                if (f93644b == null) {
                    f93644b = x70.a.b(f93643a);
                }
            }
        }
        return f93644b;
    }

    public static void b(Context context) {
        f93643a = context;
    }
}
