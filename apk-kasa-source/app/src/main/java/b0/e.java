package b0;

import android.util.Log;
import b0.a;
import java.io.File;
import java.io.IOException;
import w.b;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f919c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w.b f921e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f920d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f917a = new j();

    @Deprecated
    protected e(File file, long j11) {
        this.f918b = file;
        this.f919c = j11;
    }

    public static a c(File file, long j11) {
        return new e(file, j11);
    }

    private synchronized w.b d() throws IOException {
        if (this.f921e == null) {
            this.f921e = w.b.w(this.f918b, 1, 1, this.f919c);
        }
        return this.f921e;
    }

    @Override // b0.a
    public void a(y.b bVar, a.b bVar2) {
        w.b bVarD;
        String strB = this.f917a.b(bVar);
        this.f920d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + bVar);
            }
            try {
                bVarD = d();
            } catch (IOException e11) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e11);
                }
            }
            if (bVarD.s(strB) != null) {
                return;
            }
            b.c cVarP = bVarD.p(strB);
            if (cVarP == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strB);
            }
            try {
                if (bVar2.a(cVarP.f(0))) {
                    cVarP.e();
                }
                cVarP.b();
            } catch (Throwable th2) {
                cVarP.b();
                throw th2;
            }
        } finally {
            this.f920d.b(strB);
        }
    }

    @Override // b0.a
    public File b(y.b bVar) {
        String strB = this.f917a.b(bVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + bVar);
        }
        try {
            b.e eVarS = d().s(strB);
            if (eVarS != null) {
                return eVarS.a(0);
            }
            return null;
        } catch (IOException e11) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e11);
            return null;
        }
    }
}
