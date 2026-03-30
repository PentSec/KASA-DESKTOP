package k00;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.f;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: ExoSimpleDecoder.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class e<I extends DecoderInputBuffer, O extends com.google.android.exoplayer2.decoder.f, E extends DecoderException> implements com.google.android.exoplayer2.decoder.c<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f80415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f80416b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f80417c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f80418d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f80419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f80420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f80422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private I f80423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f80424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f80425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f80427m;

    /* JADX INFO: compiled from: ExoSimpleDecoder.java */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            e.this.u();
        }
    }

    protected e(I[] iArr, O[] oArr) {
        this.f80419e = iArr;
        this.f80421g = iArr.length;
        for (int i11 = 0; i11 < this.f80421g; i11++) {
            ((I[]) this.f80419e)[i11] = g();
        }
        this.f80420f = oArr;
        this.f80422h = oArr.length;
        for (int i12 = 0; i12 < this.f80422h; i12++) {
            ((O[]) this.f80420f)[i12] = h();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f80415a = aVar;
        aVar.start();
    }

    private boolean f() {
        return !this.f80417c.isEmpty() && this.f80422h > 0;
    }

    private boolean k() throws InterruptedException {
        E e11;
        E e12;
        synchronized (this.f80416b) {
            while (!this.f80426l && !f()) {
                this.f80416b.wait();
            }
            if (this.f80426l) {
                return false;
            }
            I iRemoveFirst = this.f80417c.removeFirst();
            O[] oArr = this.f80420f;
            int i11 = this.f80422h - 1;
            this.f80422h = i11;
            O o11 = oArr[i11];
            boolean z11 = this.f80425k;
            this.f80425k = false;
            if (iRemoveFirst.isEndOfStream()) {
                o11.addFlag(4);
                try {
                    e12 = (E) n(iRemoveFirst, o11, z11);
                } catch (Exception e13) {
                    e12 = (E) i(e13);
                }
                if (e12 != null) {
                    synchronized (this.f80416b) {
                        this.f80424j = e12;
                    }
                    return false;
                }
            } else {
                if (iRemoveFirst.isDecodeOnly()) {
                    o11.addFlag(Integer.MIN_VALUE);
                }
                try {
                    e11 = (E) j(iRemoveFirst, o11, z11);
                } catch (OutOfMemoryError e14) {
                    e11 = (E) i(e14);
                } catch (RuntimeException e15) {
                    e11 = (E) i(e15);
                }
                if (e11 != null) {
                    synchronized (this.f80416b) {
                        this.f80424j = e11;
                    }
                    return false;
                }
            }
            synchronized (this.f80416b) {
                if (this.f80425k) {
                    o11.release();
                } else if (o11.isDecodeOnly()) {
                    this.f80427m++;
                    o11.release();
                } else {
                    o11.skippedOutputBufferCount = this.f80427m;
                    this.f80427m = 0;
                    this.f80418d.addLast(o11);
                }
                r(iRemoveFirst);
            }
            return true;
        }
    }

    private void o() {
        if (f()) {
            this.f80416b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends com.google.android.exoplayer2.decoder.DecoderException */
    private void p() throws E, DecoderException {
        E e11 = this.f80424j;
        if (e11 != null) {
            throw e11;
        }
    }

    private void r(I i11) {
        i11.clear();
        I[] iArr = this.f80419e;
        int i12 = this.f80421g;
        this.f80421g = i12 + 1;
        iArr[i12] = i11;
    }

    private void t(O o11) {
        o11.clear();
        O[] oArr = this.f80420f;
        int i11 = this.f80422h;
        this.f80422h = i11 + 1;
        oArr[i11] = o11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        do {
            try {
            } catch (InterruptedException e11) {
                throw new IllegalStateException(e11);
            }
        } while (k());
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void flush() {
        synchronized (this.f80416b) {
            this.f80425k = true;
            this.f80427m = 0;
            I i11 = this.f80423i;
            if (i11 != null) {
                r(i11);
                this.f80423i = null;
            }
            while (!this.f80417c.isEmpty()) {
                r(this.f80417c.removeFirst());
            }
            while (!this.f80418d.isEmpty()) {
                this.f80418d.removeFirst().release();
            }
        }
    }

    protected abstract I g();

    protected abstract O h();

    protected abstract E i(Throwable th2);

    @Nullable
    protected abstract E j(I i11, O o11, boolean z11);

    @Override // com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final I a() throws DecoderException {
        I i11;
        synchronized (this.f80416b) {
            p();
            com.google.android.exoplayer2.util.a.g(this.f80423i == null);
            int i12 = this.f80421g;
            if (i12 == 0) {
                i11 = null;
            } else {
                I[] iArr = this.f80419e;
                int i13 = i12 - 1;
                this.f80421g = i13;
                i11 = iArr[i13];
            }
            this.f80423i = i11;
        }
        return i11;
    }

    @Nullable
    public O m() throws DecoderException {
        synchronized (this.f80416b) {
            p();
            if (this.f80418d.isEmpty()) {
                return null;
            }
            return this.f80418d.removeFirst();
        }
    }

    @Nullable
    protected abstract E n(I i11, O o11, boolean z11);

    @Override // com.google.android.exoplayer2.decoder.c
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void d(I i11) throws DecoderException {
        synchronized (this.f80416b) {
            p();
            com.google.android.exoplayer2.util.a.a(i11 == this.f80423i);
            this.f80417c.addLast(i11);
            o();
            this.f80423i = null;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    @CallSuper
    public void release() {
        synchronized (this.f80416b) {
            this.f80426l = true;
            this.f80416b.notify();
        }
        try {
            this.f80415a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @CallSuper
    protected void s(O o11) {
        synchronized (this.f80416b) {
            t(o11);
            o();
        }
    }

    protected final void v(int i11) {
        com.google.android.exoplayer2.util.a.g(this.f80421g == this.f80419e.length);
        for (I i12 : this.f80419e) {
            i12.g(i11);
        }
    }
}
