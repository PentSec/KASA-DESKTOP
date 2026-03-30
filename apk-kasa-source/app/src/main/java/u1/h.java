package u1;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s1.b f90377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90378b;

    public h(@NonNull s1.b bVar, @NonNull byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f90377a = bVar;
        this.f90378b = bArr;
    }

    public byte[] a() {
        return this.f90378b;
    }

    public s1.b b() {
        return this.f90377a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f90377a.equals(hVar.f90377a)) {
            return Arrays.equals(this.f90378b, hVar.f90378b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f90377a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f90378b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f90377a + ", bytes=[...]}";
    }
}
