package i;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f77664b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LruCache<String, com.airbnb.lottie.e> f77665a = new LruCache<>(20);

    @VisibleForTesting
    f() {
    }

    public static f b() {
        return f77664b;
    }

    @Nullable
    public com.airbnb.lottie.e a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f77665a.get(str);
    }

    public void c(@Nullable String str, com.airbnb.lottie.e eVar) {
        if (str == null) {
            return;
        }
        this.f77665a.put(str, eVar);
    }
}
