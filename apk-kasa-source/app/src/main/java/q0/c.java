package q0;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: EmptySignature.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements y.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f86848b = new c();

    private c() {
    }

    @NonNull
    public static c c() {
        return f86848b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
    }
}
