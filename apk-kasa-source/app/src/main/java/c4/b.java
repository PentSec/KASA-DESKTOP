package c4;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.inject.Provider;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends c4.a>, Provider<Object>> f1628a = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    @KeepForSdk
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends c4.a> f1629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Provider<Object> f1630b;

        final Class<? extends c4.a> a() {
            return this.f1629a;
        }

        final Provider<Object> b() {
            return this.f1630b;
        }
    }

    @KeepForSdk
    public b(Set<a> set) {
        for (a aVar : set) {
            this.f1628a.put(aVar.a(), aVar.b());
        }
    }
}
