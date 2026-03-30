package o1;

import android.content.Context;
import androidx.annotation.RequiresPermission;
import ze0.q;

/* JADX INFO: compiled from: ReactiveNetwork.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static q<a> a(Context context) {
        return b(context, c.c() ? new q1.b() : c.b() ? new q1.a() : new q1.c());
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static q<a> b(Context context, p1.a aVar) {
        c.a(context, "context == null");
        c.a(aVar, "strategy == null");
        return aVar.a(context);
    }
}
