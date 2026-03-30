package s4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: ActivityScopedCache.java */
/* JADX INFO: loaded from: classes2.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f88716a = new ArrayMap();

    /* JADX INFO: compiled from: ActivityScopedCache.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u4.a<?> f88717a;

        a() {
        }
    }

    c() {
    }

    public void a() {
        this.f88716a.clear();
    }

    @Nullable
    public <P> P b(@NonNull String str) {
        a aVar = this.f88716a.get(str);
        if (aVar == null) {
            return null;
        }
        return (P) aVar.f88717a;
    }

    public void c(@NonNull String str, @NonNull u4.a<? extends u4.b> aVar) {
        if (str == null) {
            throw new NullPointerException("ViewId is null");
        }
        if (aVar == null) {
            throw new NullPointerException("Presenter is null");
        }
        a aVar2 = this.f88716a.get(str);
        if (aVar2 != null) {
            aVar2.f88717a = aVar;
            return;
        }
        a aVar3 = new a();
        aVar3.f88717a = aVar;
        this.f88716a.put(str, aVar3);
    }

    public void d(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("View Id is null");
        }
        this.f88716a.remove(str);
    }
}
