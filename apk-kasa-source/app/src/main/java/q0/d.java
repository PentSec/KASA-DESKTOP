package q0;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import r0.i;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements y.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f86849b;

    public d(@NonNull Object obj) {
        this.f86849b = i.d(obj);
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f86849b.toString().getBytes(y.b.f92954a));
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f86849b.equals(((d) obj).f86849b);
        }
        return false;
    }

    @Override // y.b
    public int hashCode() {
        return this.f86849b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f86849b + '}';
    }
}
