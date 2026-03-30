package b0;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import s0.a;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0.f<y.b, String> f939a = new r0.f<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool<b> f940b = s0.a.d(10, new a());

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements a.d<b> {
        a() {
        }

        @Override // s0.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s0.c f943b = s0.c.a();

        b(MessageDigest messageDigest) {
            this.f942a = messageDigest;
        }

        @Override // s0.a.f
        @NonNull
        public s0.c f() {
            return this.f943b;
        }
    }

    private String a(y.b bVar) {
        b bVar2 = (b) r0.i.d(this.f940b.acquire());
        try {
            bVar.b(bVar2.f942a);
            return r0.j.x(bVar2.f942a.digest());
        } finally {
            this.f940b.release(bVar2);
        }
    }

    public String b(y.b bVar) {
        String strG;
        synchronized (this.f939a) {
            strG = this.f939a.g(bVar);
        }
        if (strG == null) {
            strG = a(bVar);
        }
        synchronized (this.f939a) {
            this.f939a.k(bVar, strG);
        }
        return strG;
    }
}
