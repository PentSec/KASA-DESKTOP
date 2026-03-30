package com.tplink.libtpaudioprocess.module;

import c50.a;
import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class AECM<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Queue<T> f68061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f68062o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    long f68063p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    T f68064q;

    public AECM(b config) {
        super(config, 0);
        this.f1673d = (config.f1655a / 1000) * 10;
        g("sampleNumPerProcess:" + this.f1673d);
        this.f1674e = 0L;
        this.f68062o = 0L;
        this.f68063p = 0L;
    }

    private native void nativeStuffFarEndSignal(byte[] input, int sampleNum, long pointer);

    private void t() {
        long j11 = this.f68062o;
        if (j11 == 0) {
            long j12 = this.f1674e;
            this.f68062o = j12;
            a.b bVar = this.f1680k;
            if (bVar != null) {
                bVar.a(j12);
                return;
            }
            return;
        }
        int i11 = this.f1673d;
        long j13 = (((long) i11) * 1000) / ((long) this.f1671b.f1655a);
        this.f68062o = j11 + j13;
        this.f68063p += j13;
        byte[] bArr = new byte[i11 * 2];
        Arrays.fill(bArr, (byte) 0);
        nativeStuffFarEndSignal(bArr, this.f1673d, q());
    }

    @Override // c50.d
    public void a() {
        super.a();
        this.f68064q = null;
        Queue<T> queue = this.f68061n;
        if (queue != null) {
            queue.clear();
        }
        this.f1674e = 0L;
        this.f68062o = 0L;
    }

    @Override // c50.d
    protected boolean j() {
        T tPeek;
        while (this.f68062o <= this.f1674e + 200 && (tPeek = this.f68061n.peek()) != null) {
            if (this.f68064q == null) {
                T t11 = (T) tPeek.copyWithoutData();
                this.f68064q = t11;
                if (t11.getByteBuffer() == null) {
                    this.f68064q.setByteBuffer(ByteBuffer.wrap(new byte[this.f1673d * 2]));
                }
                this.f68064q.setTimestamp(e(tPeek));
                this.f68064q.setPtsUs(d(tPeek));
            }
            b(this.f68061n, this.f68064q);
            if (this.f68064q.getByteBuffer().remaining() == 0) {
                long timestamp = this.f68064q.getTimestamp() + this.f68063p;
                this.f68062o = timestamp;
                if (Math.abs(this.f1674e - timestamp) <= this.f1671b.f1656b) {
                    nativeStuffFarEndSignal(this.f68064q.getByteBuffer().array(), this.f1673d, q());
                }
                this.f68064q = null;
            }
        }
        return true;
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor, c50.d
    protected int l(byte[] input, byte[] output) {
        return super.l(input, output);
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor
    protected native long nativeConstruct();

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor, c50.d
    protected boolean p() {
        if (this.f1674e - this.f68062o <= this.f1671b.f1656b) {
            return false;
        }
        t();
        return true;
    }

    public void u(Queue<T> refQueue) {
        this.f68061n = refQueue;
    }

    public void v() {
    }
}
