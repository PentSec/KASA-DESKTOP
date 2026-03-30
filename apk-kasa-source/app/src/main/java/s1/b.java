package s1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88531a;

    private b(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f88531a = str;
    }

    public static b b(@NonNull String str) {
        return new b(str);
    }

    public String a() {
        return this.f88531a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f88531a.equals(((b) obj).f88531a);
        }
        return false;
    }

    public int hashCode() {
        return this.f88531a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f88531a + "\"}";
    }
}
