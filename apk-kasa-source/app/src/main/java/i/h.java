package i;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    T f77670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    T f77671b;

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void b(T t11, T t12) {
        this.f77670a = t11;
        this.f77671b = t12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return a(pair.first, this.f77670a) && a(pair.second, this.f77671b);
    }

    public int hashCode() {
        T t11 = this.f77670a;
        int iHashCode = t11 == null ? 0 : t11.hashCode();
        T t12 = this.f77671b;
        return iHashCode ^ (t12 != null ? t12.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f77670a) + SSLClient.WHITE_SPACE + String.valueOf(this.f77671b) + "}";
    }
}
