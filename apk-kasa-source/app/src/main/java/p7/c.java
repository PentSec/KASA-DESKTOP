package p7;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: CloudRepositoryStore.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, a> f86322a = new HashMap<>();

    public final void a() {
        Iterator<a> it = this.f86322a.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        this.f86322a.clear();
    }

    final a b(String str) {
        return this.f86322a.get(str);
    }

    final void c(String str, a aVar) {
        a aVarPut = this.f86322a.put(str, aVar);
        if (aVarPut != null) {
            aVarPut.d();
        }
    }
}
