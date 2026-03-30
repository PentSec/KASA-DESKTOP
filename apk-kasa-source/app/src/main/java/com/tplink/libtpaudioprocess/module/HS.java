package com.tplink.libtpaudioprocess.module;

import c50.b;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpaudioprocess.NativeAudioProcessor;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class HS<T extends AudioProcessFrame> extends NativeAudioProcessor<T> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f68067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f68070q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int[] f68071r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68072s;

    public HS(b config) {
        super(config, 6);
        int[] iArr = new int[20];
        this.f68071r = iArr;
        this.f68072s = 0;
        this.f1673d = 768;
        Arrays.fill(iArr, 0);
        g("sampleNumPerProcess:" + this.f1673d);
        this.f68067n = config.f1657c;
        this.f68070q = config.f1658d;
        this.f68068o = config.f1659e;
        this.f68069p = config.f1660f;
        g("isUseAec:" + this.f68067n);
        nativeSetUseAec(this.f68067n, q());
        nativeSetMode(this.f68068o, q());
        nativeSetReduce(this.f68069p, q());
    }

    private native void nativeSetMode(int mode, long pointer);

    private native void nativeSetReduce(boolean reduce, long pointer);

    private native void nativeSetUseAec(boolean useAec, long pointer);

    private boolean t() {
        for (int i11 : this.f68071r) {
            if (Integer.valueOf(i11).intValue() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // c50.d
    protected void b(Queue<T> queue, T t11) {
        ByteBuffer byteBuffer = t11.getByteBuffer();
        T tPeek = queue.peek();
        if (tPeek == null) {
            return;
        }
        int[] iArr = this.f68071r;
        int i11 = this.f68072s;
        this.f68072s = i11 + 1;
        iArr[i11 % iArr.length] = tPeek.isVad() ? 1 : 0;
        boolean zT = t();
        ByteBuffer byteBuffer2 = tPeek.getByteBuffer();
        while (byteBuffer.remaining() >= byteBuffer2.remaining()) {
            byteBuffer.put(byteBuffer2.array(), byteBuffer2.position(), byteBuffer2.remaining());
            queue.remove();
            tPeek = queue.peek();
            if (tPeek == null) {
                break;
            } else {
                byteBuffer2 = tPeek.getByteBuffer();
            }
        }
        if (byteBuffer.hasRemaining() && tPeek != null && byteBuffer.remaining() <= byteBuffer2.remaining()) {
            byteBuffer2.get(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.limit());
            if (!byteBuffer2.hasRemaining()) {
                queue.remove();
            }
        }
        t11.setVad(zT);
    }

    @Override // c50.d
    protected void i(int processRet, T inputFrame, T outputFrame) {
        if (this.f68070q) {
            nativeProcessWithVadMark(inputFrame.isVad(), inputFrame.getByteBuffer().array(), this.f1673d, outputFrame.getByteBuffer().array(), q());
        }
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor, c50.d
    protected int l(byte[] input, byte[] output) {
        if (this.f68070q) {
            return 0;
        }
        return super.l(input, output);
    }

    @Override // com.tplink.libtpaudioprocess.NativeAudioProcessor
    protected native long nativeConstruct();

    protected native int nativeProcessWithVadMark(boolean vadMark, byte[] input, int sampleNum, byte[] output, long pointer);

    public void u(int mode, boolean reduce, boolean useVad) {
        this.f68068o = mode;
        this.f68069p = reduce;
        this.f68070q = useVad;
        nativeSetMode(mode, q());
        nativeSetReduce(reduce, q());
    }
}
