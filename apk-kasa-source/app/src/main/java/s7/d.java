package s7;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HolderAccountContext.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements p7.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f88750b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p7.c f88751a = new p7.c();

    /* JADX INFO: compiled from: HolderAccountContext.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<n7.b, d> f88752a;

        void a(n7.b bVar) {
            d dVarRemove = this.f88752a.remove(bVar);
            if (dVarRemove != null) {
                dVarRemove.e();
            }
        }

        d b(n7.b bVar) {
            d dVar = this.f88752a.get(bVar);
            if (dVar != null) {
                return dVar;
            }
            d dVar2 = new d();
            this.f88752a.put(bVar, dVar2);
            return dVar2;
        }

        private b() {
            this.f88752a = new HashMap();
        }
    }

    public static void c(n7.b bVar) {
        f88750b.a(bVar);
    }

    public static d d(n7.b bVar) {
        return f88750b.b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f88751a.a();
    }

    @Override // p7.d
    @NonNull
    public p7.c a() {
        return this.f88751a;
    }
}
