package y;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap<d<?>, Object> f92961b = new CachedHashCodeArrayMap();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(@NonNull d<T> dVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        dVar.g(obj, messageDigest);
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        for (int i11 = 0; i11 < this.f92961b.size(); i11++) {
            f(this.f92961b.keyAt(i11), this.f92961b.valueAt(i11), messageDigest);
        }
    }

    @Nullable
    public <T> T c(@NonNull d<T> dVar) {
        return this.f92961b.containsKey(dVar) ? (T) this.f92961b.get(dVar) : dVar.c();
    }

    public void d(@NonNull e eVar) {
        this.f92961b.putAll((SimpleArrayMap<? extends d<?>, ? extends Object>) eVar.f92961b);
    }

    @NonNull
    public <T> e e(@NonNull d<T> dVar, @NonNull T t11) {
        this.f92961b.put(dVar, t11);
        return this;
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f92961b.equals(((e) obj).f92961b);
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return this.f92961b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f92961b + '}';
    }
}
