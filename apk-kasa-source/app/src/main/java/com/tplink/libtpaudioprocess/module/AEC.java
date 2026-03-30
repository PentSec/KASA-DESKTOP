package com.tplink.libtpaudioprocess.module;

import c50.a;
import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class AEC<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Queue<T> f68056n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f68057o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    long f68058p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    T f68059q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f68060r;

    public AEC(b config) {
        super(config, 1);
        this.f1673d = (config.f1655a / 1000) * 10;
        g("sampleNumPerProcess:" + this.f1673d);
        this.f1674e = 0L;
        this.f68057o = 0L;
        this.f68058p = 0L;
        this.f68060r = false;
    }

    private native void nativeSetFarValue(float farValue, long pointer);

    private native void nativeStuffFarEndSignal(byte[] input, int sampleNum, long pointer);

    private void t() {
        long j11 = this.f68057o;
        if (j11 == 0) {
            long j12 = this.f1674e;
            this.f68057o = j12;
            a.b bVar = this.f1680k;
            if (bVar != null) {
                bVar.a(j12);
                return;
            }
            return;
        }
        long j13 = this.f1674e - j11;
        int i11 = (int) ((((long) this.f1671b.f1655a) * j13) / 1000);
        this.f68057o = j11 + j13;
        this.f68058p += j13;
        byte[] bArr = new byte[i11 * 2];
        Arrays.fill(bArr, (byte) 0);
        nativeStuffFarEndSignal(bArr, i11, q());
    }

    @Override // c50.d
    public void a() {
        super.a();
        this.f68059q = null;
        Queue<T> queue = this.f68056n;
        if (queue != null) {
            queue.clear();
        }
        this.f1674e = 0L;
        this.f68057o = 0L;
    }

    @Override // c50.d
    protected boolean j() {
        T tPeek;
        while (this.f68057o <= this.f1674e + 200 && (tPeek = this.f68056n.peek()) != null) {
            if (this.f68059q == null) {
                T t11 = (T) tPeek.copyWithoutData();
                this.f68059q = t11;
                if (t11.getByteBuffer() == null) {
                    this.f68059q.setByteBuffer(ByteBuffer.wrap(new byte[this.f1673d * 2]));
                }
                this.f68059q.setTimestamp(e(tPeek));
                this.f68059q.setPtsUs(d(tPeek));
            }
            b(this.f68056n, this.f68059q);
            if (this.f68059q.getByteBuffer().remaining() == 0) {
                long timestamp = this.f68059q.getTimestamp() + this.f68058p;
                this.f68057o = timestamp;
                if (Math.abs(this.f1674e - timestamp) <= this.f1671b.f1656b) {
                    nativeStuffFarEndSignal(this.f68059q.getByteBuffer().array(), this.f1673d, q());
                }
                this.f68059q = null;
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
        if (this.f1674e - this.f68057o <= this.f1671b.f1656b) {
            return false;
        }
        t();
        return true;
    }

    public void u(float farValue) {
        nativeSetFarValue(farValue, q());
    }

    public void v(Queue<T> refQueue) {
        this.f68056n = refQueue;
    }

    public void w() {
    }
}
