package com.bumptech.glide.load.resource.gif;

import a0.d;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.h;
import com.bumptech.glide.i;
import com.bumptech.glide.request.g;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import r0.j;

/* JADX INFO: compiled from: GifFrameLoader.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x.a f3089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f3090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f3091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i f3092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f3093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h<Bitmap> f3097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0063a f3098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C0063a f3100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f3101m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y.h<Bitmap> f3102n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C0063a f3103o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3104p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3105q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3106r;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifFrameLoader.java */
    @VisibleForTesting
    static class C0063a extends o0.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f3107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f3108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f3109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f3110g;

        C0063a(Handler handler, int i11, long j11) {
            this.f3107d = handler;
            this.f3108e = i11;
            this.f3109f = j11;
        }

        Bitmap a() {
            return this.f3110g;
        }

        @Override // o0.k
        public void b(@Nullable Drawable drawable) {
            this.f3110g = null;
        }

        @Override // o0.k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Bitmap bitmap, @Nullable p0.d<? super Bitmap> dVar) {
            this.f3110g = bitmap;
            this.f3107d.sendMessageAtTime(this.f3107d.obtainMessage(1, this), this.f3109f);
        }
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1) {
                a.this.m((C0063a) message.obj);
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            a.this.f3092d.m((C0063a) message.obj);
            return false;
        }
    }

    a(com.bumptech.glide.c cVar, x.a aVar, int i11, int i12, y.h<Bitmap> hVar, Bitmap bitmap) {
        this(cVar.f(), com.bumptech.glide.c.u(cVar.h()), aVar, null, i(com.bumptech.glide.c.u(cVar.h()), i11, i12), hVar, bitmap);
    }

    private static y.b g() {
        return new q0.d(Double.valueOf(Math.random()));
    }

    private static h<Bitmap> i(i iVar, int i11, int i12) {
        return iVar.f().d(g.y0(com.bumptech.glide.load.engine.h.f2865b).v0(true).p0(true).f0(i11, i12));
    }

    private void l() {
        if (!this.f3094f || this.f3095g) {
            return;
        }
        if (this.f3096h) {
            r0.i.a(this.f3103o == null, "Pending target must be null when starting from the first frame");
            this.f3089a.b();
            this.f3096h = false;
        }
        C0063a c0063a = this.f3103o;
        if (c0063a != null) {
            this.f3103o = null;
            m(c0063a);
            return;
        }
        this.f3095g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f3089a.h());
        this.f3089a.f();
        this.f3100l = new C0063a(this.f3090b, this.f3089a.c(), jUptimeMillis);
        this.f3097i.d(g.z0(g())).Q0(this.f3089a).F0(this.f3100l);
    }

    private void n() {
        Bitmap bitmap = this.f3101m;
        if (bitmap != null) {
            this.f3093e.c(bitmap);
            this.f3101m = null;
        }
    }

    private void p() {
        if (this.f3094f) {
            return;
        }
        this.f3094f = true;
        this.f3099k = false;
        l();
    }

    private void q() {
        this.f3094f = false;
    }

    void a() {
        this.f3091c.clear();
        n();
        q();
        C0063a c0063a = this.f3098j;
        if (c0063a != null) {
            this.f3092d.m(c0063a);
            this.f3098j = null;
        }
        C0063a c0063a2 = this.f3100l;
        if (c0063a2 != null) {
            this.f3092d.m(c0063a2);
            this.f3100l = null;
        }
        C0063a c0063a3 = this.f3103o;
        if (c0063a3 != null) {
            this.f3092d.m(c0063a3);
            this.f3103o = null;
        }
        this.f3089a.clear();
        this.f3099k = true;
    }

    ByteBuffer b() {
        return this.f3089a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        C0063a c0063a = this.f3098j;
        return c0063a != null ? c0063a.a() : this.f3101m;
    }

    int d() {
        C0063a c0063a = this.f3098j;
        if (c0063a != null) {
            return c0063a.f3108e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f3101m;
    }

    int f() {
        return this.f3089a.g();
    }

    int h() {
        return this.f3106r;
    }

    int j() {
        return this.f3089a.d() + this.f3104p;
    }

    int k() {
        return this.f3105q;
    }

    @VisibleForTesting
    void m(C0063a c0063a) {
        this.f3095g = false;
        if (this.f3099k) {
            this.f3090b.obtainMessage(2, c0063a).sendToTarget();
            return;
        }
        if (!this.f3094f) {
            if (this.f3096h) {
                this.f3090b.obtainMessage(2, c0063a).sendToTarget();
                return;
            } else {
                this.f3103o = c0063a;
                return;
            }
        }
        if (c0063a.a() != null) {
            n();
            C0063a c0063a2 = this.f3098j;
            this.f3098j = c0063a;
            for (int size = this.f3091c.size() - 1; size >= 0; size--) {
                this.f3091c.get(size).a();
            }
            if (c0063a2 != null) {
                this.f3090b.obtainMessage(2, c0063a2).sendToTarget();
            }
        }
        l();
    }

    void o(y.h<Bitmap> hVar, Bitmap bitmap) {
        this.f3102n = (y.h) r0.i.d(hVar);
        this.f3101m = (Bitmap) r0.i.d(bitmap);
        this.f3097i = this.f3097i.d(new g().s0(hVar));
        this.f3104p = j.h(bitmap);
        this.f3105q = bitmap.getWidth();
        this.f3106r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f3099k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f3091c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f3091c.isEmpty();
        this.f3091c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f3091c.remove(bVar);
        if (this.f3091c.isEmpty()) {
            q();
        }
    }

    a(d dVar, i iVar, x.a aVar, Handler handler, h<Bitmap> hVar, y.h<Bitmap> hVar2, Bitmap bitmap) {
        this.f3091c = new ArrayList();
        this.f3092d = iVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f3093e = dVar;
        this.f3090b = handler;
        this.f3097i = hVar;
        this.f3089a = aVar;
        o(hVar2, bitmap);
    }
}
