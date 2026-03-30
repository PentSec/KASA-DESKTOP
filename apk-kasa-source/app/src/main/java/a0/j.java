package a0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LruBitmapPool.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f17k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Bitmap.Config> f19b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f21d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f22e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f26i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f27j;

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    j(long j11, k kVar, Set<Bitmap.Config> set) {
        this.f20c = j11;
        this.f22e = j11;
        this.f18a = kVar;
        this.f19b = set;
        this.f21d = new b();
    }

    @TargetApi(26)
    private static void f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @NonNull
    private static Bitmap g(int i11, int i12, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f17k;
        }
        return Bitmap.createBitmap(i11, i12, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f24g + ", misses=" + this.f25h + ", puts=" + this.f26i + ", evictions=" + this.f27j + ", currentSize=" + this.f23f + ", maxSize=" + this.f22e + "\nStrategy=" + this.f18a);
    }

    private void j() {
        q(this.f22e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i11 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i11 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static k l() {
        return new m();
    }

    @Nullable
    private synchronized Bitmap m(int i11, int i12, @Nullable Bitmap.Config config) {
        Bitmap bitmapD;
        f(config);
        bitmapD = this.f18a.d(i11, i12, config != null ? config : f17k);
        if (bitmapD == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f18a.a(i11, i12, config));
            }
            this.f25h++;
        } else {
            this.f24g++;
            this.f23f -= (long) this.f18a.b(bitmapD);
            this.f21d.b(bitmapD);
            p(bitmapD);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f18a.a(i11, i12, config));
        }
        h();
        return bitmapD;
    }

    @TargetApi(19)
    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j11) {
        while (this.f23f > j11) {
            Bitmap bitmapRemoveLast = this.f18a.removeLast();
            if (bitmapRemoveLast == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    i();
                }
                this.f23f = 0L;
                return;
            }
            this.f21d.b(bitmapRemoveLast);
            this.f23f -= (long) this.f18a.b(bitmapRemoveLast);
            this.f27j++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f18a.e(bitmapRemoveLast));
            }
            h();
            bitmapRemoveLast.recycle();
        }
    }

    @Override // a0.d
    @SuppressLint({"InlinedApi"})
    public void a(int i11) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i11);
        }
        if (i11 >= 40 || i11 >= 20) {
            b();
        } else if (i11 >= 20 || i11 == 15) {
            q(n() / 2);
        }
    }

    @Override // a0.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0L);
    }

    @Override // a0.d
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f18a.b(bitmap) <= this.f22e && this.f19b.contains(bitmap.getConfig())) {
                int iB = this.f18a.b(bitmap);
                this.f18a.c(bitmap);
                this.f21d.a(bitmap);
                this.f26i++;
                this.f23f += (long) iB;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f18a.e(bitmap));
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f18a.e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f19b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // a0.d
    @NonNull
    public Bitmap d(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM = m(i11, i12, config);
        if (bitmapM == null) {
            return g(i11, i12, config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // a0.d
    @NonNull
    public Bitmap e(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM = m(i11, i12, config);
        return bitmapM == null ? g(i11, i12, config) : bitmapM;
    }

    public long n() {
        return this.f22e;
    }

    public j(long j11) {
        this(j11, l(), k());
    }

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private static final class b implements a {
        b() {
        }

        @Override // a0.j.a
        public void a(Bitmap bitmap) {
        }

        @Override // a0.j.a
        public void b(Bitmap bitmap) {
        }
    }
}
