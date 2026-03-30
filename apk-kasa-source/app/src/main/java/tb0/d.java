package tb0;

import android.content.Context;
import android.os.HandlerThread;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: TinyDiskLogAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements v6.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile d f90057f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v6.c f90058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f90059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<ub0.c> f90060c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Long> f90061d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v6.d f90062e;

    private d(Context context, Map<String, Pair<Boolean, String>> map, v6.d dVar) {
        this.f90062e = dVar;
        HandlerThread handlerThread = new HandlerThread("AndroidTinyFileLogger");
        handlerThread.start();
        h hVar = new h(context, handlerThread.getLooper());
        this.f90059b = hVar;
        this.f90058a = c.d(context).c(false).d(new v6.b(hVar)).b(map).a();
    }

    public static d d(Context context) {
        return e(context, Collections.emptyMap(), null);
    }

    public static d e(Context context, Map<String, Pair<Boolean, String>> map, v6.d dVar) {
        if (f90057f == null) {
            synchronized (d.class) {
                if (f90057f == null) {
                    f90057f = new d(context, map, dVar);
                }
            }
        }
        return f90057f;
    }

    public static d f(Context context, v6.d dVar) {
        return e(context, Collections.emptyMap(), dVar);
    }

    private boolean g(String str) {
        List<ub0.c> list = this.f90060c;
        if (list != null && this.f90061d != null) {
            for (ub0.c cVar : list) {
                if (cVar.c()) {
                    String strA = cVar.a();
                    Long l11 = this.f90061d.get(strA);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (l11 == null) {
                        this.f90061d.put(strA, Long.valueOf(jCurrentTimeMillis));
                    } else if (str.contains(strA)) {
                        if (jCurrentTimeMillis - l11.longValue() <= cVar.b()) {
                            return true;
                        }
                        this.f90061d.put(strA, Long.valueOf(jCurrentTimeMillis));
                        return false;
                    }
                }
            }
        }
        return false;
    }

    @Override // v6.d
    public void a(int i11, @Nullable String str, @NonNull String str2) {
        if (g(str2)) {
            return;
        }
        this.f90058a.a(i11, str, str2);
    }

    @Override // v6.d
    public boolean b(int i11, @Nullable String str) {
        v6.d dVar = this.f90062e;
        if (dVar != null) {
            return dVar.b(i11, str);
        }
        return true;
    }

    public Future<String> c() {
        return this.f90059b.e();
    }
}
