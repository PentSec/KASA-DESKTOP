package com.google.android.exoplayer2.decoder;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.f;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: SimpleDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<I extends DecoderInputBuffer, O extends f, E extends DecoderException> implements c<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f4417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4418b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f4419c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f4420d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f4421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f4422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private I f4425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f4426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4429m;

    /* JADX INFO: compiled from: SimpleDecoder.java */
    class a extends Thread {
        a(String name) {
            super(name);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            g.this.t();
        }
    }

    protected g(I[] iArr, O[] oArr) {
        this.f4421e = iArr;
        this.f4423g = iArr.length;
        for (int i11 = 0; i11 < this.f4423g; i11++) {
            ((I[]) this.f4421e)[i11] = g();
        }
        this.f4422f = oArr;
        this.f4424h = oArr.length;
        for (int i12 = 0; i12 < this.f4424h; i12++) {
            ((O[]) this.f4422f)[i12] = h();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f4417a = aVar;
        aVar.start();
    }

    private boolean f() {
        return !this.f4419c.isEmpty() && this.f4424h > 0;
    }

    private boolean k() throws InterruptedException {
        E e11;
        synchronized (this.f4418b) {
            while (!this.f4428l && !f()) {
                this.f4418b.wait();
            }
            if (this.f4428l) {
                return false;
            }
            I iRemoveFirst = this.f4419c.removeFirst();
            O[] oArr = this.f4422f;
            int i11 = this.f4424h - 1;
            this.f4424h = i11;
            O o11 = oArr[i11];
            boolean z11 = this.f4427k;
            this.f4427k = false;
            if (iRemoveFirst.isEndOfStream()) {
                o11.addFlag(4);
            } else {
                if (iRemoveFirst.isDecodeOnly()) {
                    o11.addFlag(Integer.MIN_VALUE);
                }
                try {
                    e11 = (E) j(iRemoveFirst, o11, z11);
                } catch (OutOfMemoryError e12) {
                    e11 = (E) i(e12);
                } catch (RuntimeException e13) {
                    e11 = (E) i(e13);
                }
                if (e11 != null) {
                    synchronized (this.f4418b) {
                        this.f4426j = e11;
                    }
                    return false;
                }
            }
            synchronized (this.f4418b) {
                if (this.f4427k) {
                    o11.release();
                } else if (o11.isDecodeOnly()) {
                    this.f4429m++;
                    o11.release();
                } else {
                    o11.skippedOutputBufferCount = this.f4429m;
                    this.f4429m = 0;
                    this.f4420d.addLast(o11);
                }
                q(iRemoveFirst);
            }
            return true;
        }
    }

    private void n() {
        if (f()) {
            this.f4418b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends com.google.android.exoplayer2.decoder.DecoderException */
    private void o() throws E, DecoderException {
        E e11 = this.f4426j;
        if (e11 != null) {
            throw e11;
        }
    }

    private void q(I inputBuffer) {
        inputBuffer.clear();
        I[] iArr = this.f4421e;
        int i11 = this.f4423g;
        this.f4423g = i11 + 1;
        iArr[i11] = inputBuffer;
    }

    private void s(O outputBuffer) {
        outputBuffer.clear();
        O[] oArr = this.f4422f;
        int i11 = this.f4424h;
        this.f4424h = i11 + 1;
        oArr[i11] = outputBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        do {
            try {
            } catch (InterruptedException e11) {
                throw new IllegalStateException(e11);
            }
        } while (k());
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final void flush() {
        synchronized (this.f4418b) {
            this.f4427k = true;
            this.f4429m = 0;
            I i11 = this.f4425i;
            if (i11 != null) {
                q(i11);
                this.f4425i = null;
            }
            while (!this.f4419c.isEmpty()) {
                q(this.f4419c.removeFirst());
            }
            while (!this.f4420d.isEmpty()) {
                this.f4420d.removeFirst().release();
            }
        }
    }

    protected abstract I g();

    protected abstract O h();

    protected abstract E i(Throwable error);

    @Nullable
    protected abstract E j(I inputBuffer, O outputBuffer, boolean reset);

    @Override // com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final I a() throws DecoderException {
        I i11;
        synchronized (this.f4418b) {
            o();
            com.google.android.exoplayer2.util.a.g(this.f4425i == null);
            int i12 = this.f4423g;
            if (i12 == 0) {
                i11 = null;
            } else {
                I[] iArr = this.f4421e;
                int i13 = i12 - 1;
                this.f4423g = i13;
                i11 = iArr[i13];
            }
            this.f4425i = i11;
        }
        return i11;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final O c() throws DecoderException {
        synchronized (this.f4418b) {
            o();
            if (this.f4420d.isEmpty()) {
                return null;
            }
            return this.f4420d.removeFirst();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void d(I inputBuffer) throws DecoderException {
        synchronized (this.f4418b) {
            o();
            com.google.android.exoplayer2.util.a.a(inputBuffer == this.f4425i);
            this.f4419c.addLast(inputBuffer);
            n();
            this.f4425i = null;
        }
    }

    @CallSuper
    protected void r(O outputBuffer) {
        synchronized (this.f4418b) {
            s(outputBuffer);
            n();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    @CallSuper
    public void release() {
        synchronized (this.f4418b) {
            this.f4428l = true;
            this.f4418b.notify();
        }
        try {
            this.f4417a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    protected final void u(int size) {
        com.google.android.exoplayer2.util.a.g(this.f4423g == this.f4421e.length);
        for (I i11 : this.f4421e) {
            i11.g(size);
        }
    }
}
