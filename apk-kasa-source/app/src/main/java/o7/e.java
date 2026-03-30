package o7;

import java.util.HashMap;
import java.util.Map;
import retrofit2.w;

/* JADX INFO: compiled from: RetrofitStore.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, w> f83957a = new HashMap();

    final w a(String str) {
        return this.f83957a.get(str);
    }

    final void b(String str, w wVar) {
        this.f83957a.put(str, wVar);
    }

    final void c(String str) {
        this.f83957a.remove(str);
    }
}
